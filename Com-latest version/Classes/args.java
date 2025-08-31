package Classes;

import java.util.ArrayList;
import java.util.List;

public class args extends ASTNode {
    private List<expr> expressions = new ArrayList<>();

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < expressions.size(); i++) {
            sb.append(expressions.get(i));
            if (i < expressions.size() - 1) sb.append(", ");
        }
        return sb.toString();
    }


    @Override
    public String generateHTML() {

        return "";
    }

    @Override
    public String generateJS() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < expressions.size(); i++) {
            sb.append(expressions.get(i).generateJS());
            if (i < expressions.size() - 1) {
                sb.append(", ");
            }
        }
        return sb.toString();
    }

    @Override
    public String generateCSS() {
        return "";
    }

    public List<expr> getExpressions() {
        return expressions;
    }

    public void setExpressions(List<expr> expressions) {
        this.expressions = expressions;
    }

    public void addExpression(expr e) {
        this.expressions.add(e);
    }
}
