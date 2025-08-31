package Classes;

public class attributes extends ASTNode {
    String s1;
    String s2;
    values v;

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("\n attributes{");
        if (s1 != null) {
            sb.append("\n" + s1);
        }
        if (s2 != null) {
            sb.append("\n" + s2);
        }
        if (v != null) {
            sb.append("\n" + v);
        }
        sb.append("\n }");
        return sb.toString();
    }
    @Override
    public String generateHTML() {
        if (v != null) return "[" + s1 + "]=\"" + v.generateJS() + "\"";
        if (s2 != null) return s1 + "=\"" + s2 + "\"";
        return s1 != null ? s1 : "";
    }

    @Override
    public String generateJS() { return ""; }
    @Override
    public String generateCSS() { return ""; }


    public values getV() {
        return v;
    }

    public void setV(values v) {
        this.v = v;
    }

    public String getS2() {
        return s2;
    }

    public void setS2(String s2) {
        this.s2 = s2;
    }

    public String getS1() {
        return s1;
    }

    public void setS1(String s1) {
        this.s1 = s1;
    }
}
