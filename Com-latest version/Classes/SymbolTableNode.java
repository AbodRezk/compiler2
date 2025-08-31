package Classes;

public class SymbolTableNode {
    Scope scope;
    String lineNumber;
    String name;
    String data;
    String procedure;
    String category;
    public SymbolTableNode(Scope scope, String lineNumber, String name, String data, String procedure, String category) {
        this.scope = scope;
        this.lineNumber = lineNumber;
        this.name = name;
        this.data = data;
        this.procedure = procedure;
        this.category = category;
    }
    public SymbolTableNode(Scope scope, String lineNumber, String name, String data, String procedure) {
        this(scope, lineNumber, name, data, procedure, "Variable");
    }

    public SymbolTableNode(Scope scope, String name) {
        this(scope, null, name, null, null, null);
    }

    public SymbolTableNode(Scope scope, String name, String procedure) {
        this(scope, null, name, null, procedure, null);
    }

    public String getCategory() {
        return category;
    }
    public void setCategory(String category) {
        this.category = category;
    }

    public String getType() {
        return data;
    }


    public String getProcedure() {
        return procedure;
    }

    public void setProcedure(String procedure) {
        this.procedure = procedure;
    }

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Scope getScope() {
        return scope;
    }

    public void setScope(Scope scope) {
        this.scope = scope;
    }

    public String getLineNumber() {
        return lineNumber;
    }

    public void setLineNumber(String lineNumber) {
        this.lineNumber = lineNumber;
    }

    @Override
    public String toString() {
        return lineNumber + "\t" + name + "\t" + data + "\t" + procedure;
    }
}

