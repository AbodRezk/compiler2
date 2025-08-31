package Classes;

public class reducerDecl extends ASTNode {
    private String identifier;
    private ASTNode value;

    public String getIdentifier() { return identifier; }
    public void setIdentifier(String identifier) { this.identifier = identifier; }

    public ASTNode getValue() { return value; }
    public void setValue(ASTNode value) { this.value = value; }

    @Override
    public String generateHTML() {
        return "<!-- Reducer: " + identifier + " -->\n" +
                (value != null ? value.generateHTML() : "");
    }

    @Override
    public String generateJS() {
        if (identifier != null && value != null) {
            return identifier + ": " + value.generateJS();
        }
        return "";
    }

    @Override
    public String generateCSS() {

        return "";
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("\nreducerDecl {");
        sb.append("\n  identifier: ").append(identifier);
        sb.append("\n  value: ").append(value);
        sb.append("\n}");
        return sb.toString();
    }
}
