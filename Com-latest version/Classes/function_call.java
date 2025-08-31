package Classes;

public class function_call extends expr {
    private String functionName;
    private args arguments;

    public String getFunctionName() { return functionName; }
    public void setFunctionName(String functionName) { this.functionName = functionName; }

    public args getArgs() { return arguments; }
    public void setArgs(args arguments) { this.arguments = arguments; }

    @Override
    public String generateHTML() {

        return "";
    }

    @Override
    public String generateJS() {
        StringBuilder sb = new StringBuilder();
        sb.append(functionName).append("(");
        if (arguments != null) {
            sb.append(arguments.generateJS());
        }
        sb.append(")");
        return sb.toString();
    }

    @Override
    public String generateCSS() {
        return "";
    }

    @Override
    public String toString() {
        return "function_call{" +
                "functionName='" + functionName + '\'' +
                ", arguments=" + arguments +
                '}';
    }
}
