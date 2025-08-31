package Classes;

public class statement extends ASTNode {
    private variable_statement variableStatement;
    private let_declaration letDeclaration;
    private assignment_statement assignmentStatement;
    private function function;
    private condition_statement conditionStatement;
    private return_statement returnStatement;
    private expression_statement expressionStatement;

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("\nstatement {");

        if (variableStatement != null) sb.append("\n  ").append(variableStatement);
        if (letDeclaration != null) sb.append("\n  ").append(letDeclaration);
        if (assignmentStatement != null) sb.append("\n  ").append(assignmentStatement);
        if (function != null) sb.append("\n  ").append(function);
        if (conditionStatement != null) sb.append("\n  ").append(conditionStatement);
        if (returnStatement != null) sb.append("\n  ").append(returnStatement);
        if (expressionStatement != null) sb.append("\n  ").append(expressionStatement);

        sb.append("\n}");
        return sb.toString();
    }


    @Override
    public String generateJS() {
        if (variableStatement != null) return variableStatement.generateJS();
        if (letDeclaration != null) return letDeclaration.generateJS();
        if (assignmentStatement != null) return assignmentStatement.generateJS();
        if (function != null) return function.generateJS();
        if (conditionStatement != null) return conditionStatement.generateJS();
        if (returnStatement != null) return returnStatement.generateJS();
        if (expressionStatement != null) return expressionStatement.generateJS();
        return "";
    }

    @Override
    public String generateHTML() {
        if (variableStatement != null) return variableStatement.generateHTML();
        if (letDeclaration != null) return letDeclaration.generateHTML();
        if (assignmentStatement != null) return assignmentStatement.generateHTML();
        if (function != null) return function.generateHTML();
        if (conditionStatement != null) return conditionStatement.generateHTML();
        if (returnStatement != null) return returnStatement.generateHTML();
        if (expressionStatement != null) return expressionStatement.generateHTML();
        return "";
    }

    @Override
    public String generateCSS() {
        if (variableStatement != null) return variableStatement.generateCSS();
        if (letDeclaration != null) return letDeclaration.generateCSS();
        if (assignmentStatement != null) return assignmentStatement.generateCSS();
        if (function != null) return function.generateCSS();
        if (conditionStatement != null) return conditionStatement.generateCSS();
        if (returnStatement != null) return returnStatement.generateCSS();
        if (expressionStatement != null) return expressionStatement.generateCSS();
        return "";
    }

    public variable_statement getVariableStatement() { return variableStatement; }
    public void setVariableStatement(variable_statement variableStatement) { this.variableStatement = variableStatement; }

    public let_declaration getLetDeclaration() { return letDeclaration; }
    public void setLetDeclaration(let_declaration letDeclaration) { this.letDeclaration = letDeclaration; }

    public assignment_statement getAssignmentStatement() { return assignmentStatement; }
    public void setAssignmentStatement(assignment_statement assignmentStatement) { this.assignmentStatement = assignmentStatement; }

    public function getFunction() { return function; }
    public void setFunction(function function) { this.function = function; }

    public condition_statement getConditionStatement() { return conditionStatement; }
    public void setConditionStatement(condition_statement conditionStatement) { this.conditionStatement = conditionStatement; }

    public return_statement getReturnStatement() { return returnStatement; }
    public void setReturnStatement(return_statement returnStatement) { this.returnStatement = returnStatement; }

    public expression_statement getExpressionStatement() { return expressionStatement; }
    public void setExpressionStatement(expression_statement expressionStatement) { this.expressionStatement = expressionStatement; }
}
