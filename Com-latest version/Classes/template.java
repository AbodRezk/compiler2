package Classes;

public class template extends ASTNode {
    private String s;
    private html html;

    public String getS() { return s; }
    public void setS(String s) { this.s = s; }

    public html getHtml() { return html; }
    public void setHtml(html html) { this.html = html; }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("\ntemplate {");
        sb.append("\n  keyword: ").append(s);
        if (html != null) sb.append("\n  ").append(html);
        sb.append("\n}");
        return sb.toString();
    }

    @Override
    public String generateJS() {

        StringBuilder sb = new StringBuilder();

        if (html != null) {
            html.generateHTML();
        }

        if (html != null) {
            String dynamicJS = html.generateJS().trim();
            if (!dynamicJS.isEmpty()) {
                sb.append(dynamicJS).append("\n");
            }
        }

        return sb.toString();
    }


    @Override
    public String generateHTML() {
        if (html != null) return html.generateHTML();
        return "";
    }

    @Override
    public String generateCSS() {
        return "";
    }
}
