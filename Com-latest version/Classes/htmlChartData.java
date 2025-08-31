package Classes;

import java.util.ArrayList;
import java.util.List;

public class htmlChartData extends ASTNode {
    private List<Object> parts = new ArrayList<>();

    public List<Object> getParts() { return parts; }
    public void setParts(List<Object> parts) { this.parts = parts; }
    public void addPart(Object part) { parts.add(part); }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("\nhtmlChartData{");
        for (Object part : parts) sb.append("\n  ").append(part);
        sb.append("\n}");
        return sb.toString();
    }

    @Override
    public String generateHTML() {
        StringBuilder sb = new StringBuilder();

        for (Object part : parts) {
            if (part == null) continue;

            if (part instanceof String) {
                sb.append((String) part);

            } else if (part instanceof interpolation interp) {

                sb.append("<span>${").append(interp.generateJS()).append("}</span>");

            } else if (part instanceof ASTNode) {
                sb.append(((ASTNode) part).generateHTML());

            } else {
                sb.append(part.toString());
            }
        }

        return sb.toString();
    }

    @Override
    public String generateJS() {
        StringBuilder sb = new StringBuilder();

        for (Object part : parts) {
            if (part == null) continue;

            if (part instanceof interpolation interp) {

            } else if (part instanceof ASTNode) {
                sb.append(((ASTNode) part).generateJS());
            }
        }
        return sb.toString();
    }

    @Override
    public String generateCSS() {
        StringBuilder sb = new StringBuilder();
        for (Object part : parts) {
            if (part instanceof interpolation interp) sb.append(interp.generateCSS());
            else if (part instanceof ASTNode) sb.append(((ASTNode) part).generateCSS());
        }
        return sb.toString();
    }
}
