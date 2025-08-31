package Classes;

public class values extends ASTNode {
    private variables variable;
    private String num;
    private String string;
    private String bool;
    private methods method;
    private array_literal al;
    private object_literal ol;
    private array a;
    private arrowFunction af;
    private boolean isUndefined;

    public boolean isUndefined() { return isUndefined; }
    public void setUndefined(boolean isUndefined) { this.isUndefined = isUndefined; }

    public arrowFunction getAf() { return af; }
    public void setAf(arrowFunction af) { this.af = af; }

    public array getA() { return a; }
    public void setA(array a) { this.a = a; }

    public object_literal getOl() { return ol; }
    public void setOl(object_literal ol) { this.ol = ol; }

    public array_literal getAl() { return al; }
    public void setAl(array_literal al) { this.al = al; }

    public methods getMethod() { return method; }
    public void setMethod(methods method) { this.method = method; }

    public String getBool() { return bool; }
    public void setBool(String bool) { this.bool = bool; }

    public String getString() { return string; }
    public void setString(String string) { this.string = string; }

    public String getNum() { return num; }
    public void setNum(String num) { this.num = num; }

    public variables getVariable() { return variable; }
    public void setVariable(variables variable) { this.variable = variable; }

    @Override
    public String generateJS() {

        if (ol != null) return ol.generateJS();
        if (al != null) return al.generateJS();
        if (a != null) return a.generateJS();
        if (af != null) return af.generateJS();
        if (method != null) return method.generateJS();
        if (variable != null) return variable.generateJS();

        if (num != null) return num;
        if (string != null) return "\"" + string.replace("\"", "\\\"") + "\"";
        if (bool != null) return bool;
        if (isUndefined) return "undefined";

        return "null";
    }


    @Override
    public String generateHTML() {
        if (num != null) return num;
        if (string != null) return string;
        if (bool != null) return bool;
        if (isUndefined) return "undefined";
        if (variable != null) return variable.getIdentifier();
        if (method != null) return method.generateHTML();
        if (af != null) return af.generateHTML();
        if (al != null) return al.generateHTML();
        if (ol != null) return ol.generateHTML();
        if (a != null) return a.generateHTML();

        return "";
    }


    @Override
    public String generateCSS() {
        if (variable != null) return variable.generateCSS();
        if (method != null) return method.generateCSS();
        if (al != null) return al.generateCSS();
        if (ol != null) return ol.generateCSS();
        if (a != null) return a.generateCSS();
        if (af != null) return af.generateCSS();
        return "";
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("\nValues {");
        if (num != null) sb.append("\n  NUMBER: ").append(num);
        if (string != null) sb.append("\n  STRING: ").append(string);
        if (bool != null) sb.append("\n  BOOL: ").append(bool);
        if (variable != null) sb.append("\n  ").append(variable);
        if (method != null) sb.append("\n  ").append(method);
        if (al != null) sb.append("\n  ").append(al);
        if (ol != null) sb.append("\n  ").append(ol);
        if (a != null) sb.append("\n  ").append(a);
        if (af != null) sb.append("\n  ").append(af);
        if (isUndefined) sb.append("\n  UNDEFINED");
        sb.append("\n}");
        return sb.toString();
    }
}
