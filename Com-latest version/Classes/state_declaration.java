package Classes;

public class state_declaration extends ASTNode {
    private String name;
    private String type;
    private values initialValue;
    private boolean mutable;

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("\nstate_declaration {");
        sb.append("\n  name: ").append(name);
        if (type != null) sb.append("\n  type: ").append(type);
        if (initialValue != null) sb.append("\n  initialValue: ").append(initialValue);
        sb.append("\n  mutable: ").append(mutable);
        sb.append("\n}");
        return sb.toString();
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public values getInitialValue() { return initialValue; }
    public void setInitialValue(values initialValue) { this.initialValue = initialValue; }

    public boolean isMutable() { return mutable; }
    public void setMutable(boolean mutable) { this.mutable = mutable; }



    @Override
    public String generateJS() {
        StringBuilder sb = new StringBuilder();

        sb.append(mutable ? "let " : "const ");
        sb.append(name);
        if (type != null) sb.append(": ").append(type);
        if (initialValue != null) sb.append(" = ").append(initialValue.generateJS());
        else sb.append(" = undefined");
        sb.append(";");
        return sb.toString();
    }

    @Override
    public String generateHTML() {

        return "<span data-bind=\"" + name + "\"></span>";
    }

    @Override
    public String generateCSS() {
        return "";
    }
}
