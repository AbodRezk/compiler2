package Classes;

public class expression_statement extends ASTNode {
    private expression expr;


    public expression getExpr() { return expr; }
    public void setExpr(expression expr) { this.expr = expr; }



    @Override
    public String generateJS() {
        if (expr == null) return ";";
        return expr.generateJS() + ";";
    }

    @Override
    public String generateHTML() {
        if (expr == null) return "<!-- empty expression_statement -->";
        StringBuilder sb = new StringBuilder();
        sb.append("<div class='expression-statement'>")
                .append(expr.generateHTML())
                .append("</div>");
        return sb.toString();
    }

    @Override
    public String generateCSS() {

        return "";
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("\nexpression_statement {");
        if (expr != null) {
            sb.append("\n  ").append(expr);
        }
        sb.append("\n}");
        return sb.toString();
    }
}
