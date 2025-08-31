package Classes;

public class structure_name extends ASTNode {
    private String identifier;


    public String getIdentifier() {
        return identifier;
    }

    public void setIdentifier(String identifier) {
        this.identifier = identifier;
    }


    public String getName() {
        return identifier;
    }

    @Override
    public String toString() {
        return "\nstructure_name { " + identifier + " }";
    }
}
