package Classes;

import java.util.ArrayList;
import java.util.List;

public class reducerBlock extends ASTNode {
    private List<reducerDecl> reducers = new ArrayList<>();

    public List<reducerDecl> getReducers() { return reducers; }
    public void setReducers(List<reducerDecl> reducers) { this.reducers = reducers; }
    public void addReducer(reducerDecl reducer) { this.reducers.add(reducer); }

    @Override
    public String generateHTML() {
        StringBuilder sb = new StringBuilder();
        sb.append("<!-- Reducer Block -->\n");
        for (reducerDecl r : reducers) {
            sb.append(r.generateHTML()).append(";\n");
        }
        return sb.toString();
    }

    @Override
    public String generateJS() {
        StringBuilder sb = new StringBuilder();
        sb.append("{");
        for (reducerDecl r : reducers) {
            sb.append(r.getIdentifier())
                    .append(": ")
                    .append(r.getValue().generateJS())
                    .append(",");
        }

        if (!reducers.isEmpty()) sb.setLength(sb.length() - 1);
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
        sb.append("\nreducerBlock {");
        for (reducerDecl r : reducers) {
            sb.append("\n  ").append(r);
        }
        sb.append("\n}");
        return sb.toString();
    }
}
