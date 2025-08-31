package Classes;

public class function_name extends ASTNode {
    private String name;

    @Override
    public String toString() {
        return "function_name{" + name + "}";
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }


    @Override
    public String generateJS() {
        return name != null ? name : "anonymous";
    }

    @Override
    public String generateHTML() {
        return "<!-- function: " + (name != null ? name : "anonymous") + " -->";
    }

    @Override
    public String generateCSS() {
        return "";
    }
}
