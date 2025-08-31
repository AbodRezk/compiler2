package Classes;

public class variable_statement extends ASTNode {
    private variables variable;
    private values value;

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("variable_statement {");
        if (variable != null) sb.append("\n  ").append(variable);
        if (value != null) sb.append("\n  = ").append(value);
        sb.append("\n}");
        return sb.toString();
    }

    @Override
    public String generateJS() {
        if (variable == null || value == null) return "";

        String varJS = variable.generateJS();
        String valJS = value.generateJS();

        if (valJS == null || valJS.trim().isEmpty()) {
            valJS = "null";
        }

        return varJS + " = " + valJS + ";";
    }


    @Override
    public String generateHTML() {
        return (value != null) ? value.generateHTML() : "";
    }

    @Override
    public String generateCSS() {
        return (value != null) ? value.generateCSS() : "";
    }

    public variables getVariable() { return variable; }
    public void setVariable(variables variable) { this.variable = variable; }

    public values getValue() { return value; }
    public void setValue(values value) { this.value = value; }
}
