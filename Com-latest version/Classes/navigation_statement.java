package Classes;

public class navigation_statement extends ASTNode {
    private String target;

    @Override
    public String toString() {
        return "navigation_statement { target: " + target + " }";
    }

    @Override
    public String generateHTML() { return ""; }

    @Override
    public String generateJS() {
        return "goToPage('" + target + "');";
    }

    @Override
    public String generateCSS() { return ""; }

    public String getTarget() { return target; }
    public void setTarget(String target) { this.target = target; }
}
