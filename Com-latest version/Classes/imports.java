package Classes;

import java.util.ArrayList;
import java.util.List;

public class imports extends ASTNode {
    private String components;
    private List<String> identifiers = new ArrayList<>();
    private String from;


    public String getComponents() { return components; }
    public void setComponents(String components) { this.components = components; }

    public List<String> getIdentifiers() { return identifiers; }
    public void setIdentifiers(List<String> identifiers) { this.identifiers = identifiers; }

    public String getFrom() { return from; }
    public void setFrom(String from) { this.from = from; }


    @Override
    public String generateHTML() {
        return "";
    }

    @Override
    public String generateJS() {
        StringBuilder sb = new StringBuilder();


        return sb.toString();
    }

    @Override
    public String generateCSS() {
        return "";
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("\n imports{");
        if (components != null) sb.append("\n components: ").append(components);
        if (!identifiers.isEmpty()) sb.append("\n identifiers: ").append(identifiers);
        if (from != null) sb.append("\n from: ").append(from);
        sb.append("\n }");
        return sb.toString();
    }
}
