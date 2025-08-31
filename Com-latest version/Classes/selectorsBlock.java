package Classes;

import java.util.ArrayList;
import java.util.List;

public class selectorsBlock extends ASTNode {
    private List<selectorDecl> selectors = new ArrayList<>();

    public List<selectorDecl> getSelectors() { return selectors; }
    public void setSelectors(List<selectorDecl> selectors) { this.selectors = selectors; }
    public void addSelector(selectorDecl selector) { this.selectors.add(selector); }

    @Override
    public String generateHTML() {
        StringBuilder sb = new StringBuilder();
        sb.append("<!-- Selectors Block -->\n");
        for (selectorDecl s : selectors) {
            sb.append(s.generateHTML()).append(";\n");
        }
        return sb.toString();
    }

    @Override
    public String generateJS() {
        StringBuilder sb = new StringBuilder();
        sb.append("{");
        for (selectorDecl s : selectors) {
            sb.append(s.getIdentifier())
                    .append(": ")
                    .append(s.getValue().generateJS())
                    .append(",");
        }

        if (!selectors.isEmpty()) sb.setLength(sb.length() - 1);
        sb.append("}");
        return sb.toString();
    }

    @Override
    public String generateCSS() {

        return "";
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("\nselectorsBlock {");
        for (selectorDecl s : selectors) {
            sb.append("\n  ").append(s);
        }
        sb.append("\n}");
        return sb.toString();
    }
}
