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

- `NumberNode2` — a leaf node holding an integer literal.
- `OperationNode2` — an internal node holding an operator (`+`, `-`, `*`, `/`) and references to a left and right `ASTNode2`.

### Building the AST

`STBuilder2` parses a space-separated infix expression into an AST using a recursive **lowest-priority operator** strategy:

- The token array is scanned right-to-left to find the last operator with the lowest precedence — this becomes the root of the current subtree. Scanning right-to-left naturally enforces left associativity, since `5 - 3 - 2` roots at the rightmost `-`, making `(5 - 3)` the left child.
- Precedence is assigned by `getPriority`: `+`/`-` → 1, `*`/`/` → 2.
- The tokens to the left of the root operator are recursively parsed as the left subtree, and the tokens to the right as the right subtree.
- When `start == end`, the token is a number and a `NumberNode2` is returned directly.

This approach naturally respects operator precedence — a `*` or `/` will never become the root when a `+` or `-` exists at the same level, so multiplication always binds tighter.

The `print(String prefix)` method renders the tree as an ASCII diagram for debugging:

```
Input:  5 + 3 * 2

+
|-- 5
\-- *
    |-- 3
    \-- 2

Result: 11
```

---

## Phase 3 — Functional Transformation and Evaluation

### Building the Prefix Form

`PrefixBuilder` contains a recursive `build(ASTNode node)` method that traverses the original AST and produces a Lisp-style prefix string without modifying the tree:

- A `NumberNode` returns its value as a string directly.
- An `OperationNode` wraps the result in parentheses: `"(" + op + " " + build(left) + " " + build(right) + ")"`.

The recursion happens naturally — left and right subtrees are built first, then assembled around the operator.

### Evaluating the Prefix Form

`PrefixEvaluation` contains a recursive `evaluatePrefix(String prefixExpression, int[] index)` method that walks the prefix string character by character using an index passed by reference via `int[]`:

- If the current token is `(`, it reads the operator, then recursively evaluates the left and right operands, closes `)`, and applies the operation.
- If the current token is a digit, it reads the full number and returns it.
- `skipSpaces` is called between tokens to handle whitespace.
- `doOperation` applies the operator using a switch expression.

### Functional Constraints Met

- No global mutable variables — `int[] index` is the only shared state and is scoped to a single evaluation call.
- Evaluation is fully recursive with no loops.
- `PrefixBuilder.build()` never modifies the original AST — it only reads node values and children.

**Example**
```
Input:        5 + 3 * 2
Prefix Form:  (+ 5 (* 3 2))
Result:       11
```