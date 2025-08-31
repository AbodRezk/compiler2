package Classes;

public class fullOperation {
    String op;
    operators operator;
    comparator co;

//    @Override
//    public String toString() {
//        StringBuilder sb=new StringBuilder();
//        sb.append("\n fullOperation {");
//       if(op!=null){sb.append("\n"+op);}
//       if(co!=null){sb.append("\n"+co);}
//       if(operator!=null){sb.append("\n"+operator);}
//        sb.append("\n }");
//        return sb.toString();
//    }

    public comparator getCo() {
        return co;
    }

    public void setCo(comparator co) {
        this.co = co;
    }

    public operators getOperator() {
        return operator;
    }

    public void setOperator(operators operator) {
        this.operator = operator;
    }

    public String getOp() {
        return op;
    }

    public void setOp(String op) {
        this.op = op;
    }
}
