package Classes;

import java.util.ArrayList;
import java.util.List;

public class array_literal extends values {
    private List<values> valuesList = new ArrayList<>();


    public List<values> getValuesList() { return valuesList; }
    public void setValuesList(List<values> valuesList) { this.valuesList = valuesList; }


    @Override
    public String generateJS() {
        StringBuilder sb = new StringBuilder();
        sb.append("[");

        if (valuesList != null && !valuesList.isEmpty()) {
            for (int i = 0; i < valuesList.size(); i++) {
                values val = valuesList.get(i);

                String valJS = "null";
                if (val != null) {
                    valJS = val.generateJS();
                    if (valJS == null || valJS.trim().isEmpty()) {
                        valJS = "null";
                    }
                }

                sb.append(valJS);

                if (i < valuesList.size() - 1) {
                    sb.append(", ");
                }
            }
        }

        sb.append("]");
        return sb.toString();
    }



    @Override
    public String generateHTML() {
        StringBuilder sb = new StringBuilder();
        if (valuesList != null) {
            for (values v : valuesList) {
                if (v != null) sb.append(v.generateHTML());
            }
        }
        return sb.toString();
    }

    @Override
    public String generateCSS() {
        StringBuilder sb = new StringBuilder();
        if (valuesList != null) {
            for (values v : valuesList) {
                if (v != null) sb.append(v.generateCSS());
            }
        }
        return sb.toString();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("array_literal[");
        if (valuesList != null && !valuesList.isEmpty()) {
            for (values v : valuesList) {
                sb.append("\n  ").append(v);
            }
        }
        sb.append("\n]");
        return sb.toString();
    }
}
