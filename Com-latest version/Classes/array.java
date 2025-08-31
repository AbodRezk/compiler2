package Classes;

import java.util.ArrayList;
import java.util.List;

public class array extends ASTNode {
    List<String> elementsList = new ArrayList<String>();
    @Override
    public String generateJS() {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        for (int i = 0; i < elementsList.size(); i++) {
            String el = elementsList.get(i);

            if (el.matches("^\\d+(\\.\\d+)?$") || el.equals("true") || el.equals("false")) {
                sb.append(el);
            } else {
                sb.append("\"").append(el).append("\"");
            }
            if (i < elementsList.size() - 1) sb.append(", ");
        }
        sb.append("]");
        return sb.toString();
    }

    @Override
    public String generateHTML() {
        return generateJS();
    }

    @Override
    public String generateCSS() {
        return "";
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (elementsList != null && !elementsList.isEmpty()) {
            sb.append("\n array{");
            for (String el : elementsList) {
                sb.append("\n  - ").append(el);
            }
            sb.append("\n }");
        }
        return sb.toString();
    }

    public List<String> getElementsList() {
        return elementsList;
    }

    public void setElementsList(List<String> elementsList) {
        this.elementsList = elementsList;
    }
}
