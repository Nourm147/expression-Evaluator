
public class OperationNode3 extends ASTNode3 {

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
