
import java.util.Scanner;

abstract class ASTNode3 {

    protected ASTNode3 left;
    protected ASTNode3 right;

    public ASTNode3(ASTNode3 left, ASTNode3 right) {
        this.left = left;
        this.right = right;
    }

    public abstract String getValue();

}

class NumberNode3 extends ASTNode3 {

    private final int value;

    public NumberNode3(int value) {
        super(null, null);
        this.value = value;
    }

    @Override
    public String getValue() {
        return String.valueOf(value);
    }

}

class OperationNode3 extends ASTNode3 {

    private final char operation;

    public OperationNode3(ASTNode3 left, ASTNode3 right, char operation) {
        super(left, right);
        this.operation = operation;
    }

    public char getOperation() {
        return operation;
    }

    @Override
    public String getValue() {
        return String.valueOf(operation);
    }

}

class PrefixBuilder {

    public String build(ASTNode3 node) {
        if (node == null) {
            return "";
        }

        StringBuilder sb = new StringBuilder();

        if (node instanceof OperationNode3) {
            sb.append("(");
        }
        sb.append(node.getValue());

        if (node instanceof OperationNode3 operationNode) {
            String left = build(operationNode.left);
            String right = build(operationNode.right);

            if (!left.isEmpty()) {
                sb.append(" ").append(left);
            }
            if (!right.isEmpty()) {
                sb.append(" ").append(right).append(")");
            }
        }

        return sb.toString();
    }

}

class PrefixEvaluation {

    public int evaluate(String prefixExpression) {
        return evaluatePrefix(prefixExpression, new int[]{0});
    }

    // use int[] to pass it by reference
    private int evaluatePrefix(String prefixExpression, int[] index) {
        skipSpaces(prefixExpression, index);
        char token = prefixExpression.charAt(index[0]);

        if (token == '(') {
            index[0]++; // skip '('
            skipSpaces(prefixExpression, index);

            char op = prefixExpression.charAt(index[0]);
            index[0]++; // skip operation

            int left = evaluatePrefix(prefixExpression, index);
            int right = evaluatePrefix(prefixExpression, index);

            skipSpaces(prefixExpression, index);
            index[0]++; // skip ')'

            return doOperation(left, right, op);
        } else {
            int number = 0;
            while (Character.isDigit(token)) {
                number = number * 10 + (token - '0');
                index[0]++;
                token = prefixExpression.charAt(index[0]);
            }
            return number;
        }
    }

    private void skipSpaces(String prefixExpression, int[] index) {
        while (prefixExpression.charAt(index[0]) == ' ') {
            index[0]++;
        }
    }

    private int doOperation(int left, int right, char operation) {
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
}

class STBuilder3 {

    public SyntaxTree3 build(String expression) {
        String[] tokens = expression.split(" ");
        return new SyntaxTree3(parseExpression(tokens, 0, tokens.length - 1));
    }

    private ASTNode3 parseExpression(String[] tokens, int start, int end) {
        if (start == end) {
            return new NumberNode3(Integer.parseInt(tokens[start]));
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
            ASTNode3 left = parseExpression(tokens, start, lastOpIndex - 1);
            ASTNode3 right = parseExpression(tokens, lastOpIndex + 1, end);
            return new OperationNode3(left, right, tokens[lastOpIndex].charAt(0));
        }

        return new NumberNode3(Integer.parseInt(tokens[start]));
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

class SyntaxTree3 {

    private ASTNode3 root;

    public SyntaxTree3(ASTNode3 root) {
        this.root = root;
    }

    public ASTNode3 getRoot() {
        return root;
    }

    public void setRoot(ASTNode3 root) {
        this.root = root;
    }

}

class Main {

    public static void main(String[] args) {
        Scanner scanner;
        scanner = new Scanner(System.in);

        String expression = scanner.nextLine();
        SyntaxTree3 tree = new STBuilder3().build(expression);

        String prefixExpression = new PrefixBuilder().build(tree.getRoot());
        System.out.println(prefixExpression);

        System.out.println(new PrefixEvaluation().evaluate(prefixExpression));
        scanner.close();
    }
}
