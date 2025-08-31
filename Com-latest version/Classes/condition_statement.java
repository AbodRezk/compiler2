package Classes;

import java.util.ArrayList;
import java.util.List;

public class condition_statement extends ASTNode {
    private if1 if1;
    private List<else1> else1List = new ArrayList<>();

    public if1 getIf1() {
        return if1;
    }

    public void setIf1(if1 if1) {
        this.if1 = if1;
    }

    public List<else1> getElse1List() {
        return else1List;
    }

    public void setElse1List(List<else1> else1List) {
        this.else1List = else1List;
    }



    @Override
    public String generateJS() {
        StringBuilder sb = new StringBuilder();

        if (if1 != null) {
            sb.append(if1.generateJS());
        }

        for (else1 e : else1List) {
            sb.append(" ").append(e.generateJS());
        }

        return sb.toString();
    }

    @Override
    public String generateHTML() {
        StringBuilder sb = new StringBuilder();

        sb.append("<!-- condition_statement start -->\n");
        if (if1 != null) {
            sb.append(if1.generateHTML()).append("\n");
        }
        for (else1 e : else1List) {
            sb.append(e.generateHTML()).append("\n");
        }
        sb.append("<!-- condition_statement end -->");

        return sb.toString();
    }

    @Override
    public String generateCSS() {

        return "";
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("\ncondition_statement{");
        sb.append("\n  ").append(if1);
        if (!else1List.isEmpty()) {
            sb.append("\n  ").append(else1List);
        }
        sb.append("\n}");
        return sb.toString();
    }
}
