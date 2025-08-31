package Classes;

public class html_attributes extends ASTNode {
    private event event;
    private ngfor ngfor;
    private ngif ngif;
    private attributes attributes;
    private htmlElement parentElement;
    public String parentid;
    public String buttonid="1000";

    public String getButtonid() {
        return buttonid;
    }

    public void setButtonid(String buttonid) {
        this.buttonid = buttonid;
    }

    public String getParentid() {
        return parentid;
    }

    public void setParentid(String parentid) {
        this.parentid = parentid;
    }

    public void setElementContext(htmlElement el) {
        this.parentElement = el;
        if (ngfor != null) ngfor.setElementContext(el);
        if (ngif != null) ngif.setElementContext(el);
    }

    public htmlElement getParentElement() {
        return parentElement;
    }

    public void setParentElement(htmlElement parentElement) {
        this.parentElement = parentElement;
    }

    public attributes getAttributes() {
        return attributes;
    }

    public void setAttributes(attributes attributes) {
        this.attributes = attributes;
    }

    public ngif getNgif() {
        return ngif;
    }

    public void setNgif(ngif ngif) {
        this.ngif = ngif;
    }

    public ngfor getNgfor() {
        return ngfor;
    }

    public void setNgfor(ngfor ngfor) {
        this.ngfor = ngfor;
    }

    public event getEvent() {
        return event;
    }

    public void setEvent(event event) {
        this.event = event;
    }

    @Override
    public String generateHTML() {
        StringBuilder sb = new StringBuilder();


        if (attributes != null) {
            String plain = attributes.generateHTML().trim();
            if (!plain.isEmpty()) sb.append(" ").append(plain);
        }


        if (ngfor != null) {
            ngfor.setElementContext(parentElement);
ngfor.setParentid(parentid);
        }
        if (ngif != null) {
            ngif.setElementContext(parentElement);
            ngif.setParentid(parentid);
        }



        return sb.toString();
    }





    private String mapEventToDomAttr(String name) {
        if (name == null) return "";
        switch (name) {
            case "click": return "onclick";
            case "input": return "oninput";
            case "change": return "onchange";
            case "submit": return "onsubmit";
            default: return "on" + name;
        }
    }


    @Override
    public String generateJS() {

        StringBuilder sb = new StringBuilder();
        if (ngif != null) {
            ngif.setElementContext(parentElement);
            sb.append(ngif.generateJS());
        }

        if (ngfor != null) {
            ngfor.setElementContext(parentElement);
            sb.append(ngfor.generateJS());

            if (event != null) {
                String listenerBody = "";
                if (event.getFunctionCall() != null) listenerBody = event.getFunctionCall().generateJS();
             else     if (event.getNavigationStmt() != null) listenerBody = event.getNavigationStmt().generateJS();
                else if (event.getStringValue() != null) listenerBody = event.getStringValue();

                if (!listenerBody.isEmpty()) {
                    sb.append("document.querySelectorAll('#")
                            .append(ngfor.getContainerId())
                            .append(" > ")
                            .append(parentElement.getTagName())
                            .append("').forEach(child => {\n")
                            .append("  child.addEventListener('")
                            .append(event.getAttribute())
                            .append("', (event) => {")
                            .append(listenerBody)
                            .append("});\n")
                            .append("});\n");
                }
            }
        } else if (event != null && parentElement != null) {

            String listenerBody = "";
           if (event.getFunctionCall() != null) listenerBody = event.getFunctionCall().generateJS();
             if (event.getNavigationStmt() != null) listenerBody = event.getNavigationStmt().generateJS();
            else if (event.getStringValue() != null) listenerBody = event.getStringValue();

            if (!listenerBody.isEmpty()) {
                if(buttonid==null){setButtonid("0");}
                sb.append("document.getElementById('")
                        .append(buttonid)
                        .append("').addEventListener('")
                        .append(event.getAttribute())
                        .append("', (event) => {")
                        .append(listenerBody)
                        .append("});\n");
            }
        }

        return sb.toString();
    }




    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("\n html_attributes{");
        if (event != null) sb.append("\n").append(event);
        if (ngfor != null) sb.append("\n").append(ngfor);
        if (ngif != null) sb.append("\n").append(ngif);
        if (attributes != null) sb.append("\n").append(attributes);
        sb.append("\n }");
        return sb.toString();
    }
}
