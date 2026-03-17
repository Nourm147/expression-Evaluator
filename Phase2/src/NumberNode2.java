
public class NumberNode2 extends ASTNode2 {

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
