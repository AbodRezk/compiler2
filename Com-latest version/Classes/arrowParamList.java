package Classes;

import java.util.ArrayList;
import java.util.List;

public class arrowParamList extends ASTNode {
    private List<arrow_param> parameters;

    public arrowParamList() {
        this.parameters = new ArrayList<>();
    }

    public void addParameter(arrow_param p) {
        if (p != null) {
            this.parameters.add(p);
        }
    }

    public List<arrow_param> getParameters() {
        return parameters;
    }

    public boolean isEmpty() {
        return parameters.isEmpty();
    }
    @Override
    public String generateJS() {
        StringBuilder sb = new StringBuilder();

        sb.append("(");
        for (int i = 0; i < parameters.size(); i++) {
            sb.append(parameters.get(i).generateJS());
            if (i < parameters.size() - 1) sb.append(", ");
        }
        sb.append(")");

        return sb.toString();
    }

    @Override
    public String generateHTML() {
        StringBuilder sb = new StringBuilder();
        for (arrow_param p : parameters) {
            sb.append(p.generateHTML());
            sb.append(" ");
        }
        return sb.toString().trim();
    }

    @Override
    public String generateCSS() {
        StringBuilder sb = new StringBuilder();
        for (arrow_param p : parameters) {
            sb.append(p.generateCSS());
            sb.append(" ");
        }
        return sb.toString().trim();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("\narrowParamList {");
        if (parameters.isEmpty()) {
            sb.append("\n  (no parameters)");
        } else {
            for (arrow_param p : parameters) {
                sb.append("\n  ").append(p);
            }
        }
        sb.append("\n}");
        return sb.toString();
    }
}
