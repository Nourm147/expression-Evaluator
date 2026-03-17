
import java.util.Scanner;

abstract class ASTNode2 {

    protected ASTNode2 left;
    protected ASTNode2 right;

    public ASTNode2(ASTNode2 left, ASTNode2 right) {
        this.left = left;
        this.right = right;
    }

    public abstract int evaluate();

    public abstract void print(String prefix);

}

class NumberNode2 extends ASTNode2 {

    private final int value;

    public NumberNode2(int value) {
        super(null, null);
        this.value = value;
    }

    @Override
    public int evaluate() {
        return value;
    }

    @Override
    public void print(String prefix) {
        System.out.println(prefix + value);
    }

}

class OperationNode2 extends ASTNode2 {

    private final char operation;

    public OperationNode2(ASTNode2 left, ASTNode2 right, char operation) {
        super(left, right);
        this.operation = operation;
    }

    public char getOperation() {
        return operation;
    }

    private int doOperation(int left, int right) {
        return switch (operation) {
            case '+' ->
                left + right;
            case '-' ->
                left - right;
            case '*' ->
                left * right;
            case '/' ->
                left / right;
            default ->
                throw new IllegalStateException("Unexpected value: " + operation);
        };
    }

    @Override
    public int evaluate() {
        return doOperation(left.evaluate(), right.evaluate());
    }

    @Override
    public void print(String prefix) {

        System.out.println(prefix + operation);

        String newPrefix = prefix.replaceAll("[^//|]", " ");
        left.print(newPrefix + "|-- ");
        right.print(newPrefix + "\\-- ");
    }
}

class STBuilder2 {

    public SyntaxTree2 build(String expression) {
        String[] tokens = expression.split(" ");
        return new SyntaxTree2(parseExpression(tokens, 0, tokens.length - 1));
    }

    private ASTNode2 parseExpression(String[] tokens, int start, int end) {
        if (start == end) {
            return new NumberNode2(Integer.parseInt(tokens[start]));
        }

        int lastOpIndex = -1;
        int lowestPriority = 3;

        // get last lowest priority operator to be the root of sub tree
        for (int i = end; i >= start; i--) {
            int priority = getPriority(tokens[i].charAt(0));
            if (priority < lowestPriority && priority != -1) {
                lowestPriority = priority;
                lastOpIndex = i;
            }
        }

        if (lastOpIndex != -1) {
            ASTNode2 left = parseExpression(tokens, start, lastOpIndex - 1);
            ASTNode2 right = parseExpression(tokens, lastOpIndex + 1, end);
            return new OperationNode2(left, right, tokens[lastOpIndex].charAt(0));
        }

        return new NumberNode2(Integer.parseInt(tokens[start]));
    }

    private int getPriority(char op) {
        return switch (op) {
            case '+', '-' ->
                1;
            case '*', '/' ->
                2;
            default ->
                -1;
        };
    }

}

class SyntaxTree2 {

    private ASTNode2 root;

    public SyntaxTree2(ASTNode2 root) {
        this.root = root;
    }

    public int evaluate() {
        if (root == null) {
            return 0;
        }
        return root.evaluate();
    }

    public void print() {
        if (root != null) {
            root.print("");
        }
    }

    public ASTNode2 getRoot() {
        return root;
    }

    public void setRoot(ASTNode2 root) {
        this.root = root;
    }

}

class Main {

    public static void main(String[] args) {
        Scanner scanner;
        scanner = new Scanner(System.in);
        STBuilder2 builder = new STBuilder2();

        String expression = scanner.nextLine();
        SyntaxTree2 tree = builder.build(expression);
        tree.print();
        System.out.println("Result: " + tree.evaluate());

        scanner.close();
    }
}
