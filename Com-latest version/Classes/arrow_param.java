package Classes;

public class arrow_param extends ASTNode {
    private String identifier;
    private boolean optional;
    private String type;

    public arrow_param() {
        this.optional = false;
        this.type = null;
    }
    @Override
    public String generateJS() {
        StringBuilder sb = new StringBuilder();
        sb.append(identifier);
        if (optional) {
            sb.append("?");
        }
        if (type != null && !type.isEmpty()) {
            sb.append(": ").append(type);
        }
        return sb.toString();
    }

    @Override
    public String generateHTML() {
        return identifier;
    }

    @Override
    public String generateCSS() {
        return "";
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("\n arrow_param {");
        sb.append("\n  identifier: ").append(identifier);
        sb.append("\n  optional: ").append(optional);
        if (type != null) {
            sb.append("\n  type: ").append(type);
        }
        sb.append("\n }");
        return sb.toString();
    }


    public String getIdentifier() { return identifier; }
    public void setIdentifier(String identifier) { this.identifier = identifier; }

    public boolean isOptional() { return optional; }
    public void setOptional(boolean optional) { this.optional = optional; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
}
