# Expression Evaluator — DSL Project

A small Domain Specific Language (DSL) for arithmetic expression evaluation, implemented across three programming paradigms.

---

## Phase 1 — Declarative + Imperative (Flex / Bison)

### Key Considerations

**Lexical Analysis (Flex)**
- Tokens are split into `NUMBER`, `OPERATOR1` (+/-), `OPERATOR2` (*//), `NEWLINE`, and parentheses.
- Character values are passed to the parser via `yylval.op` so the grammar actions can switch on `'+'`, `'-'`, `'*'`, `'/'`.
- Unknown characters are reported to stderr without crashing — flex does not return a token, so bison's error recovery kicks in naturally.

**Grammar Design (Bison)**
- Two expression levels enforce operator precedence without `%prec` directives:
  - `expr1` handles `+` and `-` (lower precedence)
  - `expr2` handles `*` and `/` (higher precedence)
- Both levels are **left-recursive** to guarantee left-to-right associativity for subtraction and division.
- Parentheses are handled at the bottom of the precedence chain as an `expr2` alternative, allowing `(expr1)` to be treated like a single value anywhere.
- A top-level `block → line` rule allows multiple expressions on separate lines.
- Division by zero is caught inside the grammar action and reported via `yyerror`.

**Error Recovery**
- The `error '\n'` rule in the `line` production catches syntax errors, prints a message, and resumes parsing on the next line.
- `yyerrok` and `yyclearin` are called after every error to reset bison's suppression state so subsequent errors on following lines are still reported.

**Compilation**
```bash
bison -d parser.y
flex lexer.l
gcc parser.tab.c lex.yy.c -o myprogram -lfl
```

**Example**
```
Input:        Output:
5 + 3          8
10 - 2 * 4     2
(4 + 6) / 2    5
5 ++ 3         Error: syntax error
```

---

## Phase 2 — Object-Oriented Interpreter (Java AST)

### Arithmetic Expression Modeling with OOP

Expressions are represented as an **Abstract Syntax Tree (AST)** where every node is a subclass of the abstract base:

```java
abstract class ASTNode {
    public abstract int evaluate();
    public abstract void print(String prefix);
}
```

Two concrete node types cover all cases:

- `NumberNode` — a leaf node holding an integer literal.
- `BinaryOpNode` — an internal node holding an operator (`+`, `-`, `*`, `/`) and references to a left and right `ASTNode`.

The parser reads a space-separated infix expression, builds the AST respecting precedence (multiplication/division bind tighter than addition/subtraction), then calls `evaluate()` which recursively computes the result bottom-up.

The `print(String prefix)` method renders the tree as an ASCII diagram for debugging:

```
Input:  5 + 3 * 2

+
|-- 5
\-- *
    |-- 3
    \-- 2

Output: 11
```

---

## Phase 3 — Functional Transformation and Evaluation

### Building the Prefix Form

A separate recursive function `toPrefix(ASTNode node)` traverses the original AST and produces a Lisp-style prefix string without modifying the tree:

- A `NumberNode` returns its value as a string.
- A `BinaryOpNode` returns `"(" + op + " " + toPrefix(left) + " " + toPrefix(right) + ")"`.

### Evaluating the Prefix Form

A recursive function `evalPrefix(String[] tokens, int[] pos)` consumes the token stream:

- If the current token is a number, return it directly.
- If it is an operator, recursively evaluate the left operand then the right operand and apply the operator.

### Functional Constraints Met

- No global mutable variables — all state is passed as function arguments or returned as values.
- Evaluation is fully recursive with no loops.
- `toPrefix` never modifies the original AST — it only reads node data.

**Example**
```
Input:        5 + 3 * 2
Prefix Form:  (+ 5 (* 3 2))
Result:       11
```