package Classes;

public class fun_param extends ASTNode {
    private String name;
    private String type;

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    @Override
    public String generateJS() {
        if (type != null) {
            return name + ": " + type;
        }
        return name;
    }

    @Override
    public String generateHTML() {
        return name;
    }

    @Override
    public String generateCSS() {
        return "";
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("\n fun_param {");
        sb.append("\n  name: ").append(name);
        if (type != null) sb.append("\n  type: ").append(type);
        sb.append("\n }");
        return sb.toString();
    }
}
