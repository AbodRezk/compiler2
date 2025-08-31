package Classes;

public class directive extends ASTNode {
    private ngfor ngfor;
    private ngif ngif;

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("\ndirective{");
        if (ngfor != null) sb.append("\n  ").append(ngfor);
        if (ngif != null) sb.append("\n  ").append(ngif);
        sb.append("\n}");
        return sb.toString();
    }


    @Override
    public String generateHTML() {
        if (ngfor != null) return ngfor.generateHTML();
        if (ngif != null) return ngif.generateHTML();
        return "";
    }

    @Override
    public String generateJS() {
        if (ngfor != null) return ngfor.generateJS();
        if (ngif != null) return ngif.generateJS();
        return "";
    }

    @Override
    public String generateCSS() {
        if (ngfor != null) return ngfor.generateCSS();
        if (ngif != null) return ngif.generateCSS();
        return "";
    }


    public ngif getNgif() { return ngif; }
    public void setNgif(ngif ngif) { this.ngif = ngif; }

    public ngfor getNgfor() { return ngfor; }
    public void setNgfor(ngfor ngfor) { this.ngfor = ngfor; }
}
