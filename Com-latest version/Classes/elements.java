package Classes;

public class elements extends ASTNode {
    htmlElement he;
    htmlChartData hcd;

    public elements() {}
    public elements(htmlElement he) { this.he = he; }

    public htmlChartData getHcd() { return hcd; }
    public void setHcd(htmlChartData hcd) { this.hcd = hcd; }

    public htmlElement getHe() { return he; }
    public void setHe(htmlElement he) { this.he = he; }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("\n elements{");
        if (he != null) sb.append("\n").append(he);
        if (hcd != null) sb.append("\n").append(hcd);
        sb.append("\n }");
        return sb.toString();
    }

    @Override
    public String generateHTML() {
        StringBuilder sb = new StringBuilder();

        if (he != null) {
            sb.append(he.generateHTML());

            if (he.getAttributesList() != null) {
                for (html_attributes attr : he.getAttributesList().getItems()) {
                    if (attr.getNgfor() != null) {

                        sb.append(attr.getNgfor().generateHTML());
                    }
                }
            }
        }

        if (hcd != null) sb.append(hcd.generateHTML());

        return sb.toString();
    }




    @Override
    public String generateJS() {
        StringBuilder sb = new StringBuilder();

        if (he != null) {
            sb.append(he.generateJS());
        }

        if (hcd != null) {
            sb.append(hcd.generateJS());
        }

        return sb.toString();
    }


    @Override
    public String generateCSS() {
        StringBuilder sb = new StringBuilder();
        if (he != null) sb.append(he.generateCSS());

        return sb.toString();
    }
}
