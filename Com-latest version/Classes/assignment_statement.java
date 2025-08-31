package Classes;

public class assignment_statement extends ASTNode {
    private variables variable;
    private expr value;

    public assignment_statement() {}

    public assignment_statement(variables variable, expr value) {
        this.variable = variable;
        this.value = value;
    }

    public variables getVariable() { return variable; }
    public void setVariable(variables variable) { this.variable = variable; }

    public expr getValue() { return value; }
    public void setValue(expr value) { this.value = value; }

    @Override
    public String toString() {
        return "\nassignment_statement { " + variable + " = " + value + " }";
    }


    @Override
    public String generateJS() {
        if (variable == null || value == null) return "";
        return variable.generateJS() + " = " + value.generateJS() + ";";
    }

    @Override
    public String generateHTML() {
        return (value != null) ? value.generateHTML() : "";
    }

    @Override
    public String generateCSS() {
        return (value != null) ? value.generateCSS() : "";
    }
}
