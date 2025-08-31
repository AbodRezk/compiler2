package Classes;

public class arrowFunction extends ASTNode {
    private arrowParamList params;
    private arrowBody body;


    public arrowParamList getParams() {
        return params;
    }

    public void setParams(arrowParamList params) {
        this.params = params;
    }

    public arrowBody getBody() {
        return body;
    }

    public void setBody(arrowBody body) {
        this.body = body;
    }


    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("\narrowFunction {");
        if (params != null) sb.append("\n  parameters: ").append(params);
        if (body != null) sb.append("\n  body: ").append(body);
        sb.append("\n}");
        return sb.toString();
    }


    @Override
    public String generateJS() {
        StringBuilder sb = new StringBuilder();
        sb.append("(");
        if (params != null) sb.append(params.generateJS());
        sb.append(") => ");
        if (body != null) sb.append(body.generateJS());
        else sb.append("{}");
        return sb.toString();
    }

    @Override
    public String generateHTML() {
        return (body != null) ? body.generateHTML() : "";
    }

    @Override
    public String generateCSS() {
        return (body != null) ? body.generateCSS() : "";
    }
}
