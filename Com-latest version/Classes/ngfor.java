package Classes;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import static java.lang.String.valueOf;

public class ngfor extends ASTNode {
    private expression expression;
    private String containerId = "for_" + UUID.randomUUID().toString().replace("-", "").substring(0, 6);
    private htmlElement elementContext;
    public String parentid;
public int LineNumber;
    private List<Integer> lineNumbers = new ArrayList<>();
    private BlockTable blockTable;

    public BlockTable getBlockTable() {
        return blockTable;
    }

    public void setBlockTable(BlockTable blockTable) {
        this.blockTable = blockTable;
    }

    public List<Integer> getLineNumbers() {
        return lineNumbers;
    }

    public void setLineNumbers(List<Integer> lineNumbers) {
        this.lineNumbers = lineNumbers;
    }

    private List<Integer> blockIds = new ArrayList<>();

    public void setBlockIds(List<Integer> ids) {
        this.blockIds = ids;
    }

    public List<Integer> getBlockIds() {
        return blockIds;
    }

    public void addBlockId(int id) {
        this.blockIds.add(id);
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
        return "*ngFor=" + (expression != null ? expression.toString() : "");
    }

    @Override
    public String generateHTML() {

        return "";
    }
    String pos="";
    @Override
    public String generateJS() {
        if (expression == null || elementContext == null) return "";

BlockTable.Block block =blockTable.getBlock(getBlockIds().get(0));
        if (block != null) {
             pos = block.getNodePosition(getLineNumbers().get(0));

        }
        String exprJS = expression.generateJS().trim();


        if ((exprJS.startsWith("\"") && exprJS.endsWith("\"")) ||
                (exprJS.startsWith("'") && exprJS.endsWith("'"))) {
            exprJS = exprJS.substring(1, exprJS.length() - 1).trim();
        }

        if (exprJS.startsWith("let ") && exprJS.contains(" of ")) {
            String[] parts = exprJS.substring(4).split("\\s+of\\s+");
            if (parts.length == 2) {
                String item = parts[0].trim();
                String collection = parts[1].trim();

                String parentId = htmlElement.peekParentId();
                if (parentId == null) parentId = "body";

                StringBuilder sb = new StringBuilder();
                sb.append(collection).append(".forEach(").append(item).append(" => {\n");
                sb.append("  const parent = document.getElementById('").append(parentid).append("');\n");
                sb.append("  const child = document.createElement('").append(elementContext.getTagName()).append("');\n");

                String innerHTML = elementContext.generateHTMLWithoutDirectives().trim();
                if (!innerHTML.isEmpty()) {
                    String tag = elementContext.getTagName();
                    if (innerHTML.startsWith("<" + tag)) {
                        innerHTML = innerHTML.replaceFirst("^<" + tag + "[^>]*>", "")
                                .replaceFirst("</" + tag + ">$", "");
                    }
                    innerHTML = innerHTML.replace("`", "\\`");
                    sb.append("  child.innerHTML = `").append(innerHTML).append("`;\n");
                }

                sb.append("  parent.appendChild(child);\n");
                if(pos.equals("first")){sb.append("");}
                if(pos.equals("last")){sb.append("});}\n");}
                if(pos.equals("only")){sb.append("});\n");}

                 return sb.toString();
            }
        }

        return "// Invalid ngFor expression: " + exprJS + "\n";
    }

}
