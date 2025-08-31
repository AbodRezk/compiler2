package Classes;

import java.util.ArrayList;
import java.util.List;

public class parameter extends ASTNode {
    private List<String> parts = new ArrayList<>();

    public void addPart(String id) {
        parts.add(id);
    }

    public List<String> getParts() {
        return parts;
    }

    public void setParts(List<String> parts) {
        this.parts = parts;
    }

    @Override
    public String generateHTML() {

        if (!parts.isEmpty()) {
            return String.join(".", parts);
        }
        return "";
    }

    @Override
    public String generateJS() {

        if (!parts.isEmpty()) {
            return String.join(".", parts);
        }
        return "";
    }

    @Override
    public String generateCSS() {
        return "";
    }

    @Override
    public String toString() {
        if (!parts.isEmpty()) {
            return "\nparameter { " + String.join(".", parts) + " }";
        }
        return "\nparameter { <empty> }";
    }
}
