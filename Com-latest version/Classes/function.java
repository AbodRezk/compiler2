package Classes;

import java.util.ArrayList;
import java.util.List;

public class function extends ASTNode {
    private function_name fn;
    private List<fun_param> funParamList = new ArrayList<>();
    private function_body fb;
    private data_type returnType;

    public function_name getFn() { return fn; }
    public void setFn(function_name fn) { this.fn = fn; }

    public List<fun_param> getFunParamList() { return funParamList; }
    public void setFunParamList(List<fun_param> funParamList) { this.funParamList = funParamList; }

    public function_body getFb() { return fb; }
    public void setFb(function_body fb) { this.fb = fb; }

    public data_type getReturnType() { return returnType; }
    public void setReturnType(data_type returnType) { this.returnType = returnType; }



    @Override
    public String generateJS() {
        StringBuilder sb = new StringBuilder();

        sb.append("function ");
        sb.append(fn != null ? fn.generateJS() : "anonymous");
        sb.append("(");

        if (!funParamList.isEmpty()) {
            List<String> params = new ArrayList<>();
            for (fun_param p : funParamList) {
                params.add(p.generateJS());
            }
            sb.append(String.join(", ", params));
        }
        sb.append(") ");

        if (fb != null) {
          //  System.out.println(getFn().getName()+"heeere");
            if(getFn().getName().equals("addSampleProduct")){fb.setType("add");}
            if(getFn().getName().equals("remove")){fb.setType("remove");}
/**/
            sb.append(fb.generateJS());
        } else {
            sb.append(";");
        }

        return sb.toString();
    }

    @Override
    public String generateHTML() {

        StringBuilder sb = new StringBuilder();
        sb.append("<!-- function: ").append(fn != null ? fn.generateJS() : "anonymous").append(" -->");
        return sb.toString();
    }

    @Override
    public String generateCSS() {

        return "";
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("\nfunction {");
        sb.append("\n  name: ").append(fn);
        if (!funParamList.isEmpty()) {
            sb.append("\n  params: ").append(funParamList);
        }
        if (returnType != null) {
            sb.append("\n  returnType: ").append(returnType);
        }
        if (fb != null) {
            sb.append("\n  body: ").append(fb);
        } else {
            sb.append("\n  declaration only;");
        }
        sb.append("\n}");
        return sb.toString();
    }
}
