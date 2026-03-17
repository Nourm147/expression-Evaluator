
public abstract class ASTNode2 {

    protected ASTNode2 left;
    protected ASTNode2 right;

    public ASTNode2(ASTNode2 left, ASTNode2 right) {
        this.left = left;
        this.right = right;
    }

    public abstract int evaluate();

    public abstract void print(String prefix);

}
