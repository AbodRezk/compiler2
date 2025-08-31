package Classes;

public class parameters extends ASTNode {
    String identifier;
    String equal;
    String colon;
    data_type dt;

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("\n paramaters{");
        if (equal != null) {
            sb.append("\n" + identifier + equal + dt);
        }
        if (colon != null) {
            sb.append("\n" + identifier + colon + dt);
        }
        sb.append("\n }");

        return sb.toString();
    }

    public data_type getDt() {
        return dt;
    }

    public void setDt(data_type dt) {
        this.dt = dt;
    }

    public String getColon() {
        return colon;
    }

    public void setColon(String colon) {
        this.colon = colon;
    }

    public String getEqual() {
        return equal;
    }

    public void setEqual(String equal) {
        this.equal = equal;
    }

    public String getIdentifier() {
        return identifier;
    }

    public void setIdentifier(String identifier) {
        this.identifier = identifier;
    }
}
