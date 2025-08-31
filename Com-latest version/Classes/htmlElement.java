package Classes;

import java.util.*;

import static java.lang.String.valueOf;

public class htmlElement extends ASTNode {
    private String tagName;
    private html_attributes_list attributesList;
    private List<elements> children = new ArrayList<>();
    private String closingTagName;
    private String innerText;
    public String elementId = "el_" + UUID.randomUUID().toString().replace("-", "").substring(0, 6);
    private static Stack<String> parentStack = new Stack<>();
    public int LineNumber;
    public int BlockID;

    public int getBlockID() {
        return BlockID;
    }

    public void setBlockID(int blockID) {
        BlockID = blockID;
    }

    public Map<String,String> pendingjs=new HashMap();

    public String getElementId() {
        return elementId;
    }

    public int getLineNumber() {
        return LineNumber;
    }

    public void setLineNumber(int lineNumber) {
        LineNumber = lineNumber;
    }

    public void setElementId(String elementId) {
        this.elementId = elementId;
    }

    public String getId() {
        return elementId;
    }

    public String getInnerText() {
        return innerText;
    }

    public void setInnerText(String innerText) {
        this.innerText = innerText;
    }

    public String getClosingTagName() {
        return closingTagName;
    }

    public void setClosingTagName(String closingTagName) {
        this.closingTagName = closingTagName;
    }

    public List<elements> getChildren() {
        return children;
    }

    public void setChildren(List<elements> children) {
        this.children = children;
    }

    public html_attributes_list getAttributesList() {
        return attributesList;
    }

    public void setAttributesList(html_attributes_list attributesList) {
        this.attributesList = attributesList;
    }

    public String getTagName() {
        return tagName;
    }

    public void setTagName(String tagName) {
        this.tagName = tagName;
    }
int counter=0;
    int order=0;
   static int buttoncounter=100;

    @Override
    public String generateHTML() {
        StringBuilder sb = new StringBuilder();

        boolean isContainer = "div".equals(tagName);
        boolean isContainerend="/div".equals(tagName);

        if (isContainer) parentStack.push(getId());

        sb.append("<").append(tagName);


        if (attributesList != null) {
            attributesList.setParentid(valueOf(counter));
            String attrs = attributesList.generateHTML().trim();
            if (!attrs.isEmpty()) sb.append(" ").append(attrs);

        }

        if ("ul".equalsIgnoreCase(tagName) && !parentStack.isEmpty()) {
            sb.append(" id=\"").append(counter).append("\"");
        }
        if ("button".equalsIgnoreCase(tagName) && !parentStack.isEmpty()) {

            sb.append(" id=\"").append(buttoncounter-8).append("\"");
            if(attributesList!=null){attributesList.setButtonid(String.valueOf(buttoncounter));}
            buttoncounter++;

        }


        sb.append(">");

        if (children != null) {
            for (elements child : children) {
                sb.append(child.generateHTML());
            }
        } else if (innerText != null && !innerText.isEmpty()) {
            sb.append(innerText);
        }

        sb.append("</").append(closingTagName != null ? closingTagName : tagName).append(">");

        if (isContainerend){ parentStack.pop();
        counter++;}

        return sb.toString();
    }

    public static String peekParentId() {
        return parentStack.isEmpty() ? null : parentStack.peek();
    }
    public String generateHTMLWithoutDirectives() {
        StringBuilder sb = new StringBuilder();
        sb.append("<").append(tagName);

        if (attributesList != null) {
            String attrs = attributesList.generateHTML().trim();
            if (!attrs.isEmpty()) sb.append(" ").append(attrs);
        }
        sb.append(">");

        if (children != null && !children.isEmpty()) {
            for (elements child : children) {
                sb.append(child.generateHTML());
            }
        } else if (innerText != null && !innerText.isEmpty()) {
            sb.append(innerText);
        }

        sb.append("</").append(closingTagName != null ? closingTagName : tagName).append(">");
        return sb.toString();
    }


    @Override
    public String generateJS() {
        StringBuilder sb = new StringBuilder();

        if (attributesList != null) {
            attributesList.setParentElement(this);
            sb.append(attributesList.generateJS());
        }

        if (children != null) {
            for (elements child : children) {
                sb.append(child.generateJS());
            }
        }

        return sb.toString();
    }


    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("\n htmlElement{");
        if (tagName != null) sb.append("\n tagName=").append(tagName);
        if (attributesList != null) sb.append("\n").append(attributesList);
        if (innerText != null && !innerText.isEmpty()) sb.append("\n innerText=").append(innerText);
        if (children != null && !children.isEmpty()) {
            sb.append("\n children=[");
            for (elements child : children) {
                sb.append(child.toString());
            }
            sb.append("\n ]");
        }
        if (closingTagName != null) sb.append("\n closingTagName=").append(closingTagName);
        sb.append("\n }");
        return sb.toString();
    }

}