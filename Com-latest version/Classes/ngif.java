package Classes;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import static java.lang.String.valueOf;

public class ngif extends ASTNode {
    private expression expression;
    private String containerId = "if_" + UUID.randomUUID().toString().replace("-", "").substring(0, 6);
    private htmlElement elementContext;
    public String parentid;
    public int LineNumber;
    private List<Integer> blockIds = new ArrayList<>();
    private BlockTable blockTable;

    public BlockTable getBlockTable() {
        return blockTable;
    }

    public void setBlockTable(BlockTable blockTable) {
        this.blockTable = blockTable;
    }
    public void setBlockIds(List<Integer> ids) {
        this.blockIds = ids;
    }

    public List<Integer> getBlockIds() {
        return blockIds;
    }

    public void addBlockId(int id) {
        this.blockIds.add(id);
    }

    private List<Integer> lineNumbers = new ArrayList<>();

    public List<Integer> getLineNumbers() {
        return lineNumbers;
    }

    public void setLineNumbers(List<Integer> lineNumbers) {
        this.lineNumbers = lineNumbers;
    }


    public int getLineNumber() {
        return LineNumber;
    }

    public void setLineNumber(int lineNumber) {
        LineNumber = lineNumber;
    }
    public String getParentid() {
        return parentid;
    }

    public void setParentid(String parentid) {
        this.parentid = parentid;
    }
    public expression getExpression() { return expression; }
    public void setExpression(expression expression) { this.expression = expression; }

    public String getContainerId() { return containerId; }
    public void setElementContext(htmlElement elementContext) {
        this.elementContext = elementContext;
    }

    @Override
    public String toString() {
        return "*ngIf=" + (expression != null ? expression.toString() : "");
    }

    @Override
    public String generateHTML() {

        return "";
    }
    @Override
    public String generateJS() {
        if (expression == null || elementContext == null) return "";
        if (expression == null || elementContext == null) return "";
        String pos ="";
        BlockTable.Block block =blockTable.getBlock(getBlockIds().get(0));
        if (block != null) {
             pos = block.getNodePosition(getLineNumbers().get(0));
//System.out.println("position"+pos);
        }
    //    System.out.println(getBlockIds()+"try");
        String condition = expression.generateJS().trim();

        if ((condition.startsWith("\"") && condition.endsWith("\"")) ||
                (condition.startsWith("'") && condition.endsWith("'"))) {
            condition = condition.substring(1, condition.length() - 1).trim();
        }

        String innerHTML = elementContext.generateHTMLWithoutDirectives().trim();

        innerHTML = innerHTML.replace("`", "\\`");


        String idToUse = (parentid != null && !parentid.isEmpty()) ? parentid : containerId;

        StringBuilder sb = new StringBuilder();
        sb.append("if (").append(condition).append(") {\n");
      //  sb.append("  const container = document.getElementById('").append(idToUse).append("');\n");
     //   sb.append("  container.innerHTML = `").append(innerHTML).append("`;\n");
      if(pos.equals("first")){sb.append("");}
        if(pos.equals("last")||pos.equals("only")){sb.append("}\n");}
        return sb.toString();
    }

}
