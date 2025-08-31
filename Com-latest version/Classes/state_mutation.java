package Classes;

import Classes.MutationType;

import static Classes.MutationType.ASSIGN;
import static Classes.MutationType.OBJECT_PROPERTY_ASSIGN;

public class state_mutation extends ASTNode {
    private String objectName;
    private String propertyName;
    private String methodName;
    private expr expression;
    private args arguments;
    private MutationType mutationType;

    @Override
    public String generateJS() {
        if (mutationType == null) return "";

        switch (mutationType) {
            case ASSIGN:

                return objectName + " = " + (expression != null ? expression.generateJS() : "undefined") + ";";

            case OBJECT_PROPERTY_ASSIGN:

                return objectName + "." + propertyName + " = " + (expression != null ? expression.generateJS() : "undefined") + ";";

            case ARRAY_PUSH:

                return objectName + "." + propertyName + ".push(" + (arguments != null ? arguments.generateJS() : "") + ");";

            case ARRAY_DELETE:

                return objectName + "." + propertyName + ".splice(" + (arguments != null ? arguments.generateJS() : "") + ");";

            case METHOD_CALL:

                return objectName + "." + propertyName + "." + methodName + "(" + (arguments != null ? arguments.generateJS() : "") + ");";

            default:
                return "";
        }
    }

    @Override
    public String generateHTML() {

        if (mutationType == OBJECT_PROPERTY_ASSIGN || mutationType == ASSIGN) {
            return "<span data-bind=\"" + objectName + (propertyName != null ? "." + propertyName : "") + "\"></span>";
        }
        return "";
    }

    @Override
    public String generateCSS() {
        return "";
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("state_mutation {");
        sb.append("\n  objectName: ").append(objectName);
        if (propertyName != null) sb.append("\n  propertyName: ").append(propertyName);
        if (methodName != null) sb.append("\n  methodName: ").append(methodName);
        if (expression != null) sb.append("\n  expression: ").append(expression);
        if (arguments != null) sb.append("\n  arguments: ").append(arguments);
        if (mutationType != null) sb.append("\n  mutationType: ").append(mutationType);
        sb.append("\n}");
        return sb.toString();
    }


    public String getObjectName() { return objectName; }
    public void setObjectName(String objectName) { this.objectName = objectName; }

    public String getPropertyName() { return propertyName; }
    public void setPropertyName(String propertyName) { this.propertyName = propertyName; }

    public String getMethodName() { return methodName; }
    public void setMethodName(String methodName) { this.methodName = methodName; }

    public expr getExpression() { return expression; }
    public void setExpression(expr expression) { this.expression = expression; }

    public args getArguments() { return arguments; }
    public void setArguments(args arguments) { this.arguments = arguments; }

    public MutationType getMutationType() { return mutationType; }
    public void setMutationType(MutationType mutationType) { this.mutationType = mutationType; }
}
