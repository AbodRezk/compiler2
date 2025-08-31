package Classes;

public class array_name extends ASTNode {
    private String arrayname;

    public String getArrayname() { return arrayname; }
    public void setArrayname(String arrayname) { this.arrayname = arrayname; }


    @Override
    public String generateJS() {
        return arrayname != null ? arrayname : "";
    }

    @Override
    public String generateHTML() {
        return "";
    }

    @Override
    public String generateCSS() {
        return "";
    }


    @Override
    public String toString() {
        return "\narray_name{" + arrayname + "\n}";
    }
}
