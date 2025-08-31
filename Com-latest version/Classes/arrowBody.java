package Classes;

public class arrowBody extends ASTNode {
    private expression expr;
    private function_body block;
    @Override
    public String generateJS() {
        StringBuilder sb = new StringBuilder();

        if (expr != null) {

            sb.append(expr.generateJS());
        } else if (block != null) {

            sb.append("{\n").append(block.generateJS()).append("\n}");
        }

        return sb.toString();
    }

    @Override
    public String generateHTML() {
        if (expr != null) return expr.generateHTML();
        if (block != null) return block.generateHTML();
        return "";
    }

    @Override
    public String generateCSS() {
        if (expr != null) return expr.generateCSS();
        if (block != null) return block.generateCSS();
        return "";
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("\n arrowBody {");

        if (expr != null) {
            sb.append("\n  expression: ").append(expr);
        }
        if (block != null) {
            sb.append("\n  block: ").append(block);
        }

        sb.append("\n }");
        return sb.toString();
    }


    public expression getExpr() { return expr; }
    public void setExpr(expression expr) { this.expr = expr; }

    public function_body getBlock() { return block; }
    public void setBlock(function_body block) { this.block = block; }
}
