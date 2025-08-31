package Classes;

import java.util.ArrayList;
import java.util.List;

public class if1 extends ASTNode {
    String if1;
    expression e;
    List<statement> statementList = new ArrayList<statement>();

    public List<statement> getStatementList() {
        return statementList;
    }

    public void setStatementList(List<statement> statementList) {
        this.statementList = statementList;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("\n if{");
        sb.append("\n" + if1 + e);
        if (statementList != null && !statementList.isEmpty()) {
            sb.append("\n" + statementList);
        }

        sb.append("\n}");
        return sb.toString();
    }


    public expression getE() {
        return e;
    }

    public void setE(expression e) {
        this.e = e;
    }

    public String getIf1() {
        return if1;
    }

    public void setIf1(String if1) {
        this.if1 = if1;
    }
}
