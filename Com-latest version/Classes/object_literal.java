package Classes;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class object_literal extends ASTNode {
    private List<String> idList = new ArrayList<>();
    private List<values> valuesList = new ArrayList<>();

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("\n object literal{");
        if (idList != null && !idList.isEmpty()) {
            for (int i = 0; i < idList.size(); i++) {
                sb.append("\n").append(idList.get(i)).append(":").append(valuesList.get(i)).append(",");
            }
        }
        sb.append("\n }");
        return sb.toString();
    }

    public Map<String, Object> toMap() {
        Map<String, Object> map = new HashMap<>();
        for (int i = 0; i < idList.size(); i++) {
            String key = idList.get(i);
            values val = valuesList.get(i);
            if (val != null) {
                Object objVal = null;
                if (val.getNum() != null) objVal = Double.valueOf(val.getNum());
                else if (val.getString() != null) objVal = val.getString();
                else if (val.getBool() != null) objVal = Boolean.valueOf(val.getBool());
                else if (val.isUndefined()) objVal = null;
                map.put(key, objVal);
            }
        }
        return map;
    }
    public static List<Map<String, Object>> toListOfMaps(List<object_literal> objects) {
        List<Map<String, Object>> result = new ArrayList<>();
        for (object_literal obj : objects) {
            result.add(obj.toMap());
        }
        return result;
    }
    @Override
    public String generateHTML() {

        return "";
    }

    @Override
    public String generateJS() {
        StringBuilder sb = new StringBuilder();
        sb.append("{");

        for (int i = 0; i < idList.size(); i++) {
            String key = idList.get(i);
            values val = valuesList.get(i);


            if (key.matches("^[a-zA-Z_$][a-zA-Z\\d_$]*$")) {
                sb.append(key).append(": ").append(val != null ? val.generateJS() : "null");
            } else {
                sb.append("\"").append(key).append("\"");
            }




            if (i < idList.size() - 1) sb.append(", ");
        }

        sb.append("}");
        return sb.toString();
    }




    @Override
    public String generateCSS() {
        return "";
    }

    public List<values> getValuesList() {
        return valuesList;
    }

    public void setValuesList(List<values> valuesList) {
        this.valuesList = valuesList;
    }

    public List<String> getIdList() {
        return idList;
    }

    public void setIdList(List<String> idList) {
        this.idList = idList;
    }
}
