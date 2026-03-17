
public class OperationNode2 extends ASTNode2 {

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
