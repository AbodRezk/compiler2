package Classes;

public class data_type extends ASTNode {
    String dt;

    public String getDt() {
        return dt;
    }

    public void setDt(String dt) {
        this.dt = dt;
    }
    @Override
    public String generateJS() {

        return dt != null ? dt : "";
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
        return dt;
    }
}
