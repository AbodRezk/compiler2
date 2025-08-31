package Classes;

import java.util.ArrayList;
import java.util.List;

public class array_declaration extends ASTNode {
    private array_name arrayName;
    private data_type dt;
    private List<array_elements> arrayElementsList = new ArrayList<>();


    public array_name getArrayName() { return arrayName; }
    public void setArrayName(array_name arrayName) { this.arrayName = arrayName; }

    public data_type getDt() { return dt; }
    public void setDt(data_type dt) { this.dt = dt; }

    public List<array_elements> getArrayElementsList() { return arrayElementsList; }
    public void setArrayElementsList(List<array_elements> arrayElementsList) { this.arrayElementsList = arrayElementsList; }

    @Override
    public String generateJS() {
        StringBuilder sb = new StringBuilder();
        if (arrayName != null && arrayElementsList != null) {
            sb.append(arrayName.generateJS())
                    .append(" = [");
            for (int i = 0; i < arrayElementsList.size(); i++) {
                sb.append(arrayElementsList.get(i).generateJS());
                if (i < arrayElementsList.size() - 1) sb.append(", ");
            }
            sb.append("];");
        }
        return sb.toString();
    }

    @Override
    public String generateHTML() {
        StringBuilder sb = new StringBuilder();
        for (array_elements el : arrayElementsList) sb.append(el.generateHTML());
        return sb.toString();
    }

    @Override
    public String generateCSS() {
        return "";
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("\narray_declaration{");
        sb.append("\n  ").append(arrayName).append(": ").append(dt);
        if (!arrayElementsList.isEmpty()) sb.append("\n  elements: ").append(arrayElementsList);
        sb.append("\n}");
        return sb.toString();
    }
}
