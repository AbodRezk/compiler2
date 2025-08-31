package Classes;

import java.util.ArrayList;
import java.util.List;

public class html extends ASTNode {
    List<elements> elementsList = new ArrayList<>();

    public List<elements> getElementsList() { return elementsList; }
    public void setElementsList(List<elements> elementsList) { this.elementsList = elementsList; }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("\nhtml{");
        if (elementsList != null && !elementsList.isEmpty()) {
            sb.append("\n").append(elementsList);
        }
        sb.append("\n}");
        return sb.toString();
    }


    @Override
    public String generateJS() {

        StringBuilder sb = new StringBuilder();
        for (elements el : elementsList) {
            String js = el.generateJS();
            if (!js.trim().isEmpty()) {
                sb.append(js).append("\n ");
            }
        }
        return sb.toString();
    }


    @Override
    public String generateHTML() {
        StringBuilder sb = new StringBuilder();
        for (elements el : elementsList) {
            sb.append(el.generateHTML());
        }
        return sb.toString();
    }


    @Override
    public String generateCSS() {
        StringBuilder sb = new StringBuilder();
        for (elements el : elementsList) {
            sb.append(el.generateCSS());
        }
        return sb.toString();
    }
}
