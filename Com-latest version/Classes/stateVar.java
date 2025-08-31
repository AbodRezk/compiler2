package Classes;

public class stateVar extends ASTNode {
    private String identifier;
    private String assign;
    private expr value;

    public String getIdentifier() { return identifier; }
    public void setIdentifier(String identifier) { this.identifier = identifier; }

    public String getAssign() { return assign; }
    public void setAssign(String assign) { this.assign = assign; }

    public expr getValue() { return value; }
    public void setValue(expr value) { this.value = value; }

    @Override
    public String generateHTML() {
        if (identifier != null && value != null) {
            return identifier + " = " + value.generateHTML();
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
        if (value != null) return value.generateCSS();
        return "";
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("\nstateVar {");
        if (identifier != null) sb.append("\n  identifier: ").append(identifier);
        if (assign != null) sb.append("\n  assign: ").append(assign);
        if (value != null) sb.append("\n  value: ").append(value);
        sb.append("\n}");
        return sb.toString();
    }
}
