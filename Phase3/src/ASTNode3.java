
public abstract class ASTNode3 {

    protected ASTNode3 left;
    protected ASTNode3 right;

    public ASTNode3(ASTNode3 left, ASTNode3 right) {
        this.left = left;
        this.right = right;
    }

    public abstract String getValue();

}
