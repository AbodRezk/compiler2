package Classes;

import java.util.ArrayList;
import java.util.List;

public class actionsBlock extends ASTNode {
    private List<actionDecl> actions = new ArrayList<>();

    public List<actionDecl> getActions() { return actions; }
    public void setActions(List<actionDecl> actions) { this.actions = actions; }
    public void addAction(actionDecl action) { this.actions.add(action); }

    @Override
    public String generateHTML() {
        StringBuilder sb = new StringBuilder();
        sb.append("<!-- Actions Block -->\n");
        for (actionDecl a : actions) {
            sb.append(a.generateHTML()).append(";\n");
        }
        return sb.toString();
    }

    @Override
    public String generateJS() {
        StringBuilder sb = new StringBuilder();
        sb.append("{");
        for (actionDecl a : actions) {
            sb.append(a.getIdentifier())
                    .append(": ")
                    .append(a.getValue().generateJS())
                    .append(",");
        }

        if (!actions.isEmpty()) sb.setLength(sb.length() - 1);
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
        sb.append("\nactionsBlock {");
        for (actionDecl a : actions) {
            sb.append("\n  ").append(a);
        }
        sb.append("\n}");
        return sb.toString();
    }
}
