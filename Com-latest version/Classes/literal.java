package Classes;

public class literal extends ASTNode {
    private String value;

    public literal(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @Override
    public String toString() {
        return "literal{" + value + "}";
    }
}
