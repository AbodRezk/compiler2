package Classes;

public class comp_attributes extends ASTNode {
    private selector s;
    private template t;


    public selector getS() { return s; }
    public void setS(selector s) { this.s = s; }

    public template getT() { return t; }
    public void setT(template t) { this.t = t; }


    @Override
    public String generateHTML() {
        StringBuilder sb = new StringBuilder();
        if (s != null) sb.append(s.generateHTML());
        if (t != null) sb.append(t.generateHTML());
        return sb.toString();
    }


    @Override
    public String generateJS() {

        StringBuilder sb = new StringBuilder();
        if (t != null) {
            sb.append(t.generateJS());
        }
        return sb.toString();
    }

    @Override
    public String generateCSS() {
        StringBuilder sb = new StringBuilder();
        if (t != null) {
            sb.append(t.generateCSS());
        }
        return sb.toString();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("comp_attributes{");
        if (s != null) sb.append("\n").append(s);
        if (t != null) sb.append("\n").append(t);
        sb.append("\n}");
        return sb.toString();
    }
}
