package Classes;

import java.util.ArrayList;
import java.util.List;

public class methods extends ASTNode {
    private variables fn;
    private List<values> funParamList = new ArrayList<>();

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("\n method {");
        sb.append("\n  fn: ").append(fn);
        if (!funParamList.isEmpty()) {
            sb.append("\n  params: ").append(funParamList);
        }
        sb.append("\n }");
        return sb.toString();
    }


    public variables getFn() { return fn; }
    public void setFn(variables fn) { this.fn = fn; }
    public List<values> getFunParamList() { return funParamList; }
    public void setFunParamList(List<values> funParamList) { this.funParamList = funParamList; }

    @Override
    public String generateJS() {
        StringBuilder sb = new StringBuilder();
        sb.append(fn.generateJS());
        sb.append("(");
        if (funParamList != null && !funParamList.isEmpty()) {
            for (int i = 0; i < funParamList.size(); i++) {
                sb.append(funParamList.get(i).generateJS());
                if (i < funParamList.size() - 1) sb.append(", ");
            }
        }
        sb.append(")");
        return sb.toString();
    }

    @Override
    public String generateHTML() {
        if (funParamList == null || funParamList.isEmpty()) return fn.generateHTML();
        StringBuilder sb = new StringBuilder();
        sb.append(fn.generateHTML()).append("(");
        for (int i = 0; i < funParamList.size(); i++) {
            sb.append(funParamList.get(i).generateHTML());
            if (i < funParamList.size() - 1) sb.append(", ");
        }
        sb.append(")");
        return sb.toString();
    }

    @Override
    public String generateCSS() {
        return "";
    }
}
