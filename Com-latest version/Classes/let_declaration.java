package Classes;

public class let_declaration extends ASTNode {
    private String name;
    private data_type type;
    private values value;

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("let_declaration {");
        sb.append("\n  name = ").append(name);
        if (type != null) sb.append("\n  type = ").append(type);
        if (value != null) sb.append("\n  value = ").append(value);
        sb.append("\n}");
        return sb.toString();
    }


    @Override
    public String generateJS() {
        StringBuilder sb = new StringBuilder("let ");
        sb.append(name);
        if (value != null) {
            sb.append(" = ").append(value.generateJS());
        }
        sb.append(";");
        return sb.toString();
    }

    @Override
    public String generateHTML() {
        return (value != null) ? value.generateHTML() : "";
    }

    @Override
    public String generateCSS() {
        return (value != null) ? value.generateCSS() : "";
    }


    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public data_type getType() { return type; }
    public void setType(data_type type) { this.type = type; }

    public values getValue() { return value; }
    public void setValue(values value) { this.value = value; }
}
