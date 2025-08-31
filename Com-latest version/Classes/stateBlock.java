package Classes;

import java.util.ArrayList;
import java.util.List;

public class stateBlock extends ASTNode {
    private List<stateVar> variables = new ArrayList<>();

    public List<stateVar> getVariables() { return variables; }
    public void setVariables(List<stateVar> variables) { this.variables = variables; }
    public void addVariable(stateVar variable) { this.variables.add(variable); }

    @Override
    public String generateHTML() {
        StringBuilder sb = new StringBuilder();
        sb.append("<!-- State Block -->\n");
        for (stateVar v : variables) {
            sb.append(v.generateHTML()).append(";\n");
        }
        return sb.toString();
    }

    @Override
    public String generateJS() {
        StringBuilder sb = new StringBuilder();
        sb.append("{");
        for (stateVar v : variables) {
            sb.append(v.getIdentifier())
                    .append(": ")
                    .append(v.getValue().generateJS())
                    .append(",");
        }

        if (!variables.isEmpty()) sb.setLength(sb.length() - 1);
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
        sb.append("\nstateBlock {");
        for (stateVar v : variables) {
            sb.append("\n  ").append(v);
        }
        sb.append("\n}");
        return sb.toString();
    }
}
