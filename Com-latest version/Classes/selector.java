package Classes;

public class selector extends ASTNode {
    private String s;

    @Override
    public String toString() {
        return "selector{" +
                "\n" + s +
                "\n}";
    }

    public String getS() {
        return s;
    }

    public void setS(String s) {
        this.s = s;
    }

    @Override
    public String generateJS() {

        return "selector: " + s + ",";
    }

    @Override
    public String generateHTML() {

        return "<!-- Selector: " + s + " -->";
    }

    @Override
    public String generateCSS() {

        return "";
    }
}
