package Classes;

public class return_statement extends ASTNode {
    private String re;
    private ASTNode expression;

    public String getRe() {
        return re;
    }

    public void setRe(String re) {
        this.re = re;
    }

    public ASTNode getExpression() {
        return expression;
    }

    public void setExpression(ASTNode expression) {
        this.expression = expression;
    }



    @Override
    public String generateJS() {
        StringBuilder sb = new StringBuilder();
        sb.append("return");
        if (expression != null) {
            sb.append(" ").append(expression.generateJS());
        }
        sb.append(";");
        return sb.toString();
    }

    @Override
    public String generateHTML() {
        StringBuilder sb = new StringBuilder();
        sb.append("<!-- return_statement -->\n");
        sb.append("<span class='keyword'>return</span>");
        if (expression != null) {
            sb.append(" <span class='expression'>")
                    .append(expression.generateHTML())
                    .append("</span>");
        }
        return sb.toString();
    }

    @Override
    public String generateCSS() {

        return "";
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("\nreturn_statement{");
        sb.append("\n  ").append(re);
        if (expression != null) {
            sb.append(" ").append(expression);
        }
        sb.append("\n}");
        return sb.toString();
    }
}
