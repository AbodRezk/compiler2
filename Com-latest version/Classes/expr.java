package Classes;

public class expr extends ASTNode {
    private String operator;
    private expr left;
    private expr right;
    private expr middle;
    private values value;

    public expr() {}

    public String getOperator() { return operator; }
    public void setOperator(String operator) { this.operator = operator; }

    public expr getLeft() { return left; }
    public void setLeft(expr left) { this.left = left; }

    public expr getRight() { return right; }
    public void setRight(expr right) { this.right = right; }

    public expr getMiddle() { return middle; }
    public void setMiddle(expr middle) { this.middle = middle; }

    public values getValue() { return value; }
    public void setValue(values value) { this.value = value; }


    @Override
    public String generateJS() {
        if (value != null) {
            return value.generateJS();
        }

        if ("?".equals(operator) && left != null && middle != null && right != null) {
            return "(" + left.generateJS() + " ? " + middle.generateJS() + " : " + right.generateJS() + ")";
        }

        if (operator != null && left != null && right != null) {
            return "(" + left.generateJS() + " " + operator + " " + right.generateJS() + ")";
        }

        if (left != null) return left.generateJS();

        return "";
    }

    @Override
    public String generateHTML() {
        if (value != null) return value.generateHTML();

        if ("?".equals(operator) && left != null && middle != null && right != null) {
            return "(" + left.generateHTML() + " ? " + middle.generateHTML() + " : " + right.generateHTML() + ")";
        }

        if (operator != null && left != null && right != null) {
            return "(" + left.generateHTML() + " " + operator + " " + right.generateHTML() + ")";
        }

        if (left != null) return left.generateHTML();

        return "";
    }

    @Override
    public String generateCSS() {
        if (value != null) return value.generateCSS();
        if (operator != null && left != null && right != null) {
            return left.generateCSS() + " " + operator + " " + right.generateCSS();
        }
        if (left != null) return left.generateCSS();
        return "";
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("\nExpr {");
        if (value != null) {
            sb.append("\n  value: ").append(value);
        } else if ("?".equals(operator)) {
            sb.append("\n  condition: ").append(left);
            sb.append("\n  trueExpr: ").append(middle);
            sb.append("\n  falseExpr: ").append(right);
        } else {
            sb.append("\n  left: ").append(left);
            sb.append("\n  operator: ").append(operator);
            sb.append("\n  right: ").append(right);
        }
        sb.append("\n}");
        return sb.toString();
    }
}
