
public class SyntaxTree2 {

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
