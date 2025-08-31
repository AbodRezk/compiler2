package Classes;

public class array_elements extends ASTNode {
    private array_literal al;
    private object_literal ol;
    private array a;


    public array_literal getAl() { return al; }
    public void setAl(array_literal al) { this.al = al; }

    public object_literal getOl() { return ol; }
    public void setOl(object_literal ol) { this.ol = ol; }

    public array getA() { return a; }
    public void setA(array a) { this.a = a; }


    @Override
    public String generateJS() {
        if (al != null) return al.generateJS();
        if (ol != null) return ol.generateJS();
        if (a != null) return a.generateJS();
        return "";
    }

    @Override
    public String generateHTML() {
        if (al != null) return al.generateHTML();
        if (ol != null) return ol.generateHTML();
        if (a != null) return a.generateHTML();
        return "";
    }

    @Override
    public String generateCSS() { return ""; }



    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (al != null) sb.append("\n").append(al);
        if (ol != null) sb.append("\n").append(ol);
        if (a != null) sb.append("\n").append(a);
        return sb.toString();
    }
}
