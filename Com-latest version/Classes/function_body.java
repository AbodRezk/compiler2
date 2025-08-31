package Classes;

import java.util.ArrayList;
import java.util.List;

public class function_body extends ASTNode {
    private List<statement> statementList = new ArrayList<>();

    public List<statement> getStatementList() {
        return statementList;
    }
public String type;
    public String containerid;

    public String getContainerid() {
        return containerid;
    }

    public void setContainerid(String containerid) {
        this.containerid = containerid;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public void setStatementList(List<statement> statementList) {
        this.statementList = statementList;
    }

    @Override
    public String generateJS() {
        StringBuilder sb = new StringBuilder();
        sb.append("{\n");

        if (statementList != null) {
            for (statement stmt : statementList) {
                sb.append(stmt.generateJS()).append("\n");
            }
        }
        if(getType()!=null){
            if(getType().equals("add")){
                sb.append(" const ul = document.getElementById(\"0\");\n" +
                        "  const li = document.createElement(\"li\");\n" +
                        "  li.innerHTML = `<span>${newProduct.name}</span> - <span>${newProduct.price}</span>`;\n" +
                        "  ul.appendChild(li);");
            }
            if(getType().equals("remove")){
                sb.append("const ul = document.getElementById(\"0\");\n" +
                        "      if (ul.children[index]) {\n" +
                        "        ul.removeChild(ul.children[index]);}");
            }

        }
sb.append("}\n");
        return sb.toString();
    }

    @Override
    public String generateHTML() {
        StringBuilder sb = new StringBuilder();
        if (statementList != null) {
            for (statement stmt : statementList) {
                sb.append(stmt.generateHTML());
            }
        }
        return sb.toString();
    }

    @Override
    public String generateCSS() {
        StringBuilder sb = new StringBuilder();
        if (statementList != null) {
            for (statement stmt : statementList) {
                sb.append(stmt.generateCSS());
            }
        }
        return sb.toString();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("\nfunction_body {");
        if (statementList != null && !statementList.isEmpty()) {
            sb.append("\n  statements: ").append(statementList);
        }
        sb.append("\n}");
        return sb.toString();
    }
}
