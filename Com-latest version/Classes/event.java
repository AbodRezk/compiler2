package Classes;

public class event extends ASTNode {
    private String attribute;
    private String stringValue;
    private navigation_statement navigationStmt;
    private function_call functionCall;
    private String targetState;

    @Override
    public String generateHTML() {
        return "";
    }

    @Override
    public String generateJS() {
        StringBuilder sb = new StringBuilder();


        if (functionCall != null) {
            sb.append(functionCall.generateJS());
        } else if (navigationStmt != null) {
            sb.append(navigationStmt.generateJS());
        } else if (stringValue != null && isValidJSExpression(stringValue)) {

            sb.append(stringValue);
        }

        return sb.toString();
    }


    private boolean isValidJSExpression(String str) {
        str = str.trim();

        if (str.matches("^[a-zA-Z_][a-zA-Z0-9_]*$")) return false;
        return true;
    }


    @Override
    public String generateCSS() { return ""; }



    public String getAttribute() { return attribute; }
    public void setAttribute(String attribute) { this.attribute = attribute; }

    public String getStringValue() { return stringValue; }
    public void setStringValue(String stringValue) { this.stringValue = stringValue; }

    public navigation_statement getNavigationStmt() { return navigationStmt; }
    public void setNavigationStmt(navigation_statement navigationStmt) { this.navigationStmt = navigationStmt; }

    public function_call getFunctionCall() { return functionCall; }
    public void setFunctionCall(function_call functionCall) { this.functionCall = functionCall; }

    public String getTargetState() { return targetState; }
    public void setTargetState(String targetState) { this.targetState = targetState; }
}
