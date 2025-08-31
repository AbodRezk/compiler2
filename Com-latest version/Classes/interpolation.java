package Classes;

public class interpolation extends ASTNode {
    private parameter p;
    private expr expression;
    private pipe pi;

    public parameter getP() { return p; }
    public void setP(parameter p) { this.p = p; }

    public expr getExpression() { return expression; }
    public void setExpression(expr expression) { this.expression = expression; }

    public pipe getPi() { return pi; }
    public void setPi(pipe pi) { this.pi = pi; }

    @Override
    public String generateHTML() {

        String exprStr = null;
        if (expression != null) exprStr = expression.generateJS();
        else if (p != null) exprStr = p.generateJS();

        if (exprStr != null) {
            return "<span data-bind=\"" + exprStr + "\"></span>";
        }
        return "";
    }

    @Override
    public String generateJS() {

        if (expression != null) return expression.generateJS();
        if (p != null) return p.generateJS();
        return "";
    }


    @Override
    public String generateCSS() {
        return "";
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("\ninterpolation{{");
        if (p != null) sb.append("\n  parameter: ").append(p);
        if (expression != null) sb.append("\n  expr: ").append(expression);
        if (pi != null) sb.append("\n  pipe: ").append(pi);
        sb.append("\n}}");
        return sb.toString();
    }
}
