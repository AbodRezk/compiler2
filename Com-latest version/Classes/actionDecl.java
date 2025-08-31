package Classes;

public class actionDecl extends ASTNode {
    private String identifier;
    private ASTNode value;

    public String getIdentifier() { return identifier; }
    public void setIdentifier(String identifier) { this.identifier = identifier; }

    public ASTNode getValue() { return value; }
    public void setValue(ASTNode value) { this.value = value; }

    @Override
    public String generateHTML() {
        if (identifier != null && value != null) {
            return "<!-- Action: " + identifier + " -->\n" + value.generateHTML();
        }
        if (value != null) return value.generateHTML();
        return "";
    }

    @Override
    public String generateJS() {
        if (identifier != null && value != null) {
            return identifier + ": " + value.generateJS();
        }
        if (value != null) return value.generateJS();
        return "";
    }

    @Override
    public String generateCSS() {

        return "";
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("\nactionDecl {");
        if (identifier != null) sb.append("\n  identifier: ").append(identifier);
        if (value != null) sb.append("\n  value: ").append(value);
        sb.append("\n}");
        return sb.toString();
    }
}
