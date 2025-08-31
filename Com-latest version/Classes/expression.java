package Classes;

public class expression extends ASTNode {
    private variables variable;
    private String equal;
    private expr value;

    public variables getVariable() { return variable; }
    public void setVariable(variables variable) { this.variable = variable; }

    public String getEqual() { return equal; }
    public void setEqual(String equal) { this.equal = equal; }

    public expr getValue() { return value; }
    public void setValue(expr value) { this.value = value; }

    @Override
    public String generateHTML() {
        if (variable != null && value != null) {
            return variable.generateHTML() + " = " + value.generateHTML();
        }
        if (value != null) return value.generateHTML();
        return "";
    }

    @Override
    public String generateJS() {
        if (variable != null && value != null) {
            return variable.generateJS() + " = " + value.generateJS();
        }
        if (value != null) return value.generateJS();
        return "";
    }


    @Override
    public String generateCSS() {
        if (value != null) {
            return value.generateCSS();
        }
        return "";
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("\nexpression {");
        if (variable != null) {
            sb.append("\n  variable: ").append(variable);
        }
        if (equal != null) {
            sb.append("\n  equal: ").append(equal);
        }
        if (value != null) {
            sb.append("\n  value: ").append(value);
        }
        sb.append("\n}");
        return sb.toString();
    }
}
