package Classes;

import java.util.ArrayList;
import java.util.List;

public class variables extends ASTNode {
    private List<values> valuesList = new ArrayList<>();
    private List<String> identifiersList = new ArrayList<>();
    private String identifier;
    private boolean isThisReference = false;

    private navigation_statement navStatement;

    public navigation_statement getNavStatement() { return navStatement; }
    public void setNavStatement(navigation_statement navStatement) { this.navStatement = navStatement; }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("\n variables{");

        if (navStatement != null) {
            sb.append("\n  ").append(navStatement);
        } else if (isThisReference) {
            sb.append("\n  this");
            if (!identifiersList.isEmpty()) {
                sb.append(".").append(String.join(".", identifiersList));
            }
        } else if (valuesList != null && !valuesList.isEmpty()) {
            sb.append("\n  ").append(identifier).append("[").append(valuesList).append("]");
        } else if (identifiersList != null && !identifiersList.isEmpty()) {
            sb.append("\n  ").append(identifiersList);
        } else if (identifier != null) {
            sb.append("\n  ").append(identifier);
        }

        sb.append("\n }");
        return sb.toString();
    }

    @Override
    public String generateHTML() {
        return "";
    }

    @Override
    public String generateJS() {
        StringBuilder sb = new StringBuilder();

        if (navStatement != null) {
            sb.append(navStatement.generateJS());
        } else if (isThisReference) {
            sb.append("this");
            if (!identifiersList.isEmpty()) sb.append(".").append(String.join(".", identifiersList));
        } else if (identifiersList != null && !identifiersList.isEmpty()) {
            sb.append(String.join(".", identifiersList));
            if (valuesList != null && !valuesList.isEmpty()) {
                for (values v : valuesList) {
                    sb.append("[").append(v.generateJS()).append("]");
                }
            }
        } else if (identifier != null) {
            sb.append(identifier);
            if (valuesList != null && !valuesList.isEmpty()) {
                for (values v : valuesList) {
                    sb.append("[").append(v.generateJS()).append("]");
                }
            }
        }

        return sb.toString();
    }


    @Override
    public String generateCSS() {
        return "";
    }

    public String getIdentifier() { return identifier; }
    public void setIdentifier(String identifier) { this.identifier = identifier; }

    public List<String> getIdentifiersList() { return identifiersList; }
    public void setIdentifiersList(List<String> identifiersList) { this.identifiersList = identifiersList; }

    public List<values> getValuesList() { return valuesList; }
    public void setValuesList(List<values> valuesList) { this.valuesList = valuesList; }

    public boolean isThisReference() { return isThisReference; }
    public void setThisReference(boolean thisReference) { isThisReference = thisReference; }
}
