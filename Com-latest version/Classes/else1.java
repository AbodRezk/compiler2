package Classes;

import java.util.ArrayList;
import java.util.List;

public class else1 extends ASTNode {
    String else1;
    expression e;
    List<statement> statementList = new ArrayList<statement>();

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("\n" + else1 + e);
        if (statementList != null && !statementList.isEmpty()) {
            sb.append("\n" + statementList);
        }
        return sb.toString();
    }

    public List<statement> getStatementList() {
        return statementList;
    }

    public void setStatementList(List<statement> statementList) {
        this.statementList = statementList;
    }

    public expression getE() {
        return e;
    }

    public void setE(expression e) {
        this.e = e;
    }

    public String getElse1() {
        return else1;
    }

    public void setElse1(String else1) {
        this.else1 = else1;
    }
}
