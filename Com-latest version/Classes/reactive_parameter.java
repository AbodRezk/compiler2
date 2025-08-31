package Classes;

import java.util.ArrayList;
import java.util.List;

public class reactive_parameter extends ASTNode {
    private List<String> parts = new ArrayList<>();

    @Override
    public String toString() {
        return String.join(".", parts);
    }


    public List<String> getParts() {
        return parts;
    }

    public void setParts(List<String> parts) {
        this.parts = parts;
    }

    public void addPart(String part) {
        this.parts.add(part);
    }
}
