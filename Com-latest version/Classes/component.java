package Classes;

import java.util.ArrayList;
import java.util.List;

public class component extends ASTNode {
    private String AT;
    private comp_attributes ca;
    private List<class_declaration> classDeclarationListList = new ArrayList<>();

    public String getAT() { return AT; }
    public void setAT(String AT) { this.AT = AT; }

    public comp_attributes getCa() { return ca; }
    public void setCa(comp_attributes ca) { this.ca = ca; }

    public List<class_declaration> getClassDeclarationListList() { return classDeclarationListList; }
    public void setClassDeclarationListList(List<class_declaration> classDeclarationListList) { this.classDeclarationListList = classDeclarationListList; }

    @Override
    public String generateJS() {

        StringBuilder sb = new StringBuilder();

        if (AT != null) sb.append("// Component: ").append(AT).append("\n");
        if (ca != null) sb.append(ca.generateJS()).append("\n");

        if (classDeclarationListList != null) {
            for (class_declaration cls : classDeclarationListList) {
                sb.append(cls.generateJS()).append("\n");
            }
        }

        return sb.toString();
    }

    @Override
    public String generateHTML() {
        StringBuilder sb = new StringBuilder();

        if (AT != null) sb.append("<!-- Component: ").append(AT).append(" -->\n");
        if (ca != null) sb.append(ca.generateHTML()).append("\n");

        if (classDeclarationListList != null) {
            for (class_declaration cls : classDeclarationListList) {
                sb.append(cls.generateHTML()).append("\n");
            }
        }

        return sb.toString();
    }

    @Override
    public String generateCSS() {
        StringBuilder sb = new StringBuilder();

        if (AT != null) sb.append("/* Component: ").append(AT).append(" */\n");
        if (ca != null) sb.append(ca.generateCSS()).append("\n");

        if (classDeclarationListList != null) {
            for (class_declaration cls : classDeclarationListList) {
                sb.append(cls.generateCSS()).append("\n");
            }
        }

        return sb.toString();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("\ncomponent{");
        if (AT != null) sb.append("\n  AT: ").append(AT);
        if (ca != null) sb.append("\n  comp_attributes: ").append(ca);
        if (classDeclarationListList != null && !classDeclarationListList.isEmpty()) {
            sb.append("\n  classDeclarations: ").append(classDeclarationListList);
        }
        sb.append("\n}");
        return sb.toString();
    }
}
