package Classes;

import java.util.ArrayList;
import java.util.List;

public class class_declaration extends ASTNode {
    private String structure;
    private structure_name sn;

    private List<parameters> parametersList = new ArrayList<>();
    private List<array_declaration> arrayDeclarationList = new ArrayList<>();
    private List<function> functionList = new ArrayList<>();
    private List<variable_statement> variableStatements = new ArrayList<>();
    private List<let_declaration> letDeclarations = new ArrayList<>();
    private List<state_declaration> stateDeclarations = new ArrayList<>();
    private List<state_mutation> stateMutations = new ArrayList<>();

    public List<state_declaration> getStateDeclarations() { return stateDeclarations; }
    public void setStateDeclarations(List<state_declaration> stateDeclarations) { this.stateDeclarations = stateDeclarations; }

    public List<state_mutation> getStateMutations() { return stateMutations; }
    public void setStateMutations(List<state_mutation> stateMutations) { this.stateMutations = stateMutations; }


    public String getStructure() { return structure; }
    public void setStructure(String structure) { this.structure = structure; }

    public structure_name getSn() { return sn; }
    public void setSn(structure_name sn) { this.sn = sn; }

    public List<parameters> getParametersList() { return parametersList; }
    public void setParametersList(List<parameters> parametersList) { this.parametersList = parametersList; }

    public List<array_declaration> getArrayDeclarationList() { return arrayDeclarationList; }
    public void setArrayDeclarationList(List<array_declaration> arrayDeclarationList) { this.arrayDeclarationList = arrayDeclarationList; }

    public List<function> getFunctionList() { return functionList; }
    public void setFunctionList(List<function> functionList) { this.functionList = functionList; }

    public List<variable_statement> getVariableStatements() { return variableStatements; }
    public void setVariableStatements(List<variable_statement> variableStatements) { this.variableStatements = variableStatements; }

    public List<let_declaration> getLetDeclarations() { return letDeclarations; }
    public void setLetDeclarations(List<let_declaration> letDeclarations) { this.letDeclarations = letDeclarations; }


    @Override
    public String generateHTML() {
        StringBuilder sb = new StringBuilder();
        if (sn != null) sb.append("<!-- Class: ").append(sn.getName()).append(" -->\n");
        for (state_declaration state : stateDeclarations) sb.append(state.generateHTML());
        for (state_mutation mutation : stateMutations) sb.append(mutation.generateHTML());
        for (variable_statement stmt : variableStatements) sb.append(stmt.generateHTML());
        for (let_declaration let : letDeclarations) sb.append(let.generateHTML());
        for (array_declaration arr : arrayDeclarationList) sb.append(arr.generateHTML());
        for (function func : functionList) sb.append(func.generateHTML());
        for (parameters param : parametersList) sb.append(param.generateHTML());

        return sb.toString();
    }


    @Override
    public String generateJS() {
        StringBuilder sb = new StringBuilder();


        sb.append("// Component: ").append(sn != null ? sn.getName() : "").append("\n\n");


        java.util.function.Function<String, String> removeThisPrefix = code -> {
            if (code != null && code.startsWith("this.")) {
                return code.substring(5);
            }
            return code;
        };

        for (variable_statement stmt : variableStatements) {
            sb.append(removeThisPrefix.apply(stmt.generateJS())).append("\n");
        }


        for (let_declaration let : letDeclarations) {
            sb.append(removeThisPrefix.apply(let.generateJS())).append("\n");
        }

        for (state_declaration state : stateDeclarations) sb.append(state.generateJS()).append("\n");
        for (state_mutation mutation : stateMutations) sb.append(mutation.generateJS()).append("\n");


        for (array_declaration arr : arrayDeclarationList) {
            sb.append(removeThisPrefix.apply(arr.generateJS())).append("\n");
        }


        for (function func : functionList) {
            String funcJS = removeThisPrefix.apply(func.generateJS());

            int startParams = funcJS.indexOf('(');
            int endParams = funcJS.indexOf(')');
            if (startParams >= 0 && endParams > startParams) {
                String params = funcJS.substring(startParams + 1, endParams);
                String cleanedParams = params.replaceAll(":\\s*\\w+", "");
                funcJS = funcJS.substring(0, startParams + 1) + cleanedParams + funcJS.substring(endParams);
            }

            sb.append(funcJS).append("\n\n");
        }


        for (parameters param : parametersList) {
            sb.append(param.generateJS()).append("\n");
        }

        return sb.toString();
    }




    @Override
    public String generateCSS() {
        StringBuilder sb = new StringBuilder();
        for (variable_statement stmt : variableStatements) sb.append(stmt.generateCSS());
        for (let_declaration let : letDeclarations) sb.append(let.generateCSS());
        for (array_declaration arr : arrayDeclarationList) sb.append(arr.generateCSS());
        for (function func : functionList) sb.append(func.generateCSS());
        for (parameters param : parametersList) sb.append(param.generateCSS());
        return sb.toString();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("\nclass_declaration {");
        sb.append("\n  structure: ").append(structure);
        sb.append("\n  name: ").append(sn);
        if (!parametersList.isEmpty()) sb.append("\n  parameters: ").append(parametersList);
        if (!arrayDeclarationList.isEmpty()) sb.append("\n  arrays: ").append(arrayDeclarationList);
        if (!functionList.isEmpty()) sb.append("\n  functions: ").append(functionList);
        if (!variableStatements.isEmpty()) sb.append("\n  variable_statements: ").append(variableStatements);
        if (!stateDeclarations.isEmpty()) sb.append("\n  state_declarations: ").append(stateDeclarations);
        if (!stateMutations.isEmpty()) sb.append("\n  state_mutations: ").append(stateMutations);

        if (!letDeclarations.isEmpty()) sb.append("\n  let_declarations: ").append(letDeclarations);
        sb.append("\n}");
        return sb.toString();
    }
}
