
public class NumberNode3 extends ASTNode3 {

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
