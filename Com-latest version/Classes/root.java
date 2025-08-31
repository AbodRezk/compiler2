package Classes;

import java.util.ArrayList;
import java.util.List;

public class root extends ASTNode {
    private List<imports> importsList = new ArrayList<>();
    private List<class_declaration> classDeclarationList = new ArrayList<>();
    private List<statement> statementList = new ArrayList<>();
    private component component;
    private storeDecl StoreDecl;

    public storeDecl getStoreDecl() {
        return StoreDecl;
    }

    public void setStoreDecl(storeDecl storeDecl) {
        StoreDecl = storeDecl;
    }

    public List<imports> getImportsList() {
        return importsList;
    }

    public void setImportsList(List<imports> importsList) {
        this.importsList = importsList;
    }

    public List<class_declaration> getClassDeclarationList() {
        return classDeclarationList;
    }

    public void setClassDeclarationList(List<class_declaration> classDeclarationList) {
        this.classDeclarationList = classDeclarationList;
    }

    public List<statement> getStatementList() {
        return statementList;
    }

    public void setStatementList(List<statement> statementList) {
        this.statementList = statementList;
    }

    public component getComponent() {
        return component;
    }

    public void setComponent(component component) {
        this.component = component;
    }


    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("\nroot{");

        if (!importsList.isEmpty()) sb.append("\nimports: ").append(importsList);
        if (!classDeclarationList.isEmpty()) sb.append("\nclasses: ").append(classDeclarationList);
        if (!statementList.isEmpty()) sb.append("\nstatements: ").append(statementList);
        if (component != null) sb.append("\ncomponent: ").append(component);

        sb.append("\n}");
        return sb.toString();
    }




    @Override
    public String generateJS() {
        StringBuilder sb = new StringBuilder();

        if (importsList != null) {
            for (ASTNode imp : importsList) {
                sb.append(imp.generateJS());
            }
        }

        if (classDeclarationList != null) {
            for (ASTNode cls : classDeclarationList) {
                sb.append(cls.generateJS()).append("\n");
            }
        }

        if (statementList != null) {
            for (ASTNode stmt : statementList) {
                sb.append(stmt.generateJS()).append("\n");
            }
        }

        if (component != null) {
            sb.append(component.generateJS());
        }
        if (StoreDecl != null) {
            sb.append(StoreDecl.generateJS());
        }

        return sb.toString();
    }

    @Override
    public String generateHTML() {
        StringBuilder sb = new StringBuilder();

        if (importsList != null) {
            for (ASTNode imp : importsList) {
                sb.append(imp.generateHTML());
            }
        }

        if (classDeclarationList != null) {
            for (ASTNode cls : classDeclarationList) {
                sb.append(cls.generateHTML());
            }
        }

        if (statementList != null) {
            for (ASTNode stmt : statementList) {
                sb.append(stmt.generateHTML());
            }
        }

        if (component != null) {
            sb.append(component.generateHTML());
        }
        if (StoreDecl != null) {
            sb.append(StoreDecl.generateHTML());
        }
        return sb.toString();
    }

    @Override
    public String generateCSS() {
        StringBuilder sb = new StringBuilder();

        if (importsList != null) {
            for (ASTNode imp : importsList) {
                sb.append(imp.generateCSS());
            }
        }

        if (classDeclarationList != null) {
            for (ASTNode cls : classDeclarationList) {
                sb.append(cls.generateCSS());
            }
        }

        if (statementList != null) {
            for (ASTNode stmt : statementList) {
                sb.append(stmt.generateCSS());
            }
        }

        if (component != null) {
            sb.append(component.generateCSS());
        }

        return sb.toString();
    }


}
