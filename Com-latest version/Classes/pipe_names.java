package Classes;

public class pipe_names extends ASTNode {
    String s;

    @Override
    public String toString() {
        return "pipe_names{" +
                "\n" + s +
                '}';
    }

    public String getS() {

        return s;
    }

    public void setS(String s) {
        this.s = s;
    }
}
