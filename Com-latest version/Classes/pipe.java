package Classes;

import java.util.ArrayList;
import java.util.List;

public class pipe extends ASTNode {
    String wall;
    pipe_names pn;
    List<values> valuesList = new ArrayList<values>();


    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("\n pipe{");
        sb.append("\n" + wall);
        sb.append("\n" + pn);
        if (valuesList != null && !valuesList.isEmpty()) {
            sb.append("\n :" + valuesList);
        }


        sb.append("\n }");
        return sb.toString();
    }


    public List<values> getValuesList() {
        return valuesList;
    }

    public void setValuesList(List<values> valuesList) {
        this.valuesList = valuesList;
    }

    public pipe_names getPn() {
        return pn;
    }

    public void setPn(pipe_names pn) {
        this.pn = pn;
    }

    public String getWall() {
        return wall;
    }

    public void setWall(String wall) {
        this.wall = wall;
    }
}
