package Classes;

import java.util.ArrayList;
import java.util.List;

public class html_attributes_list extends ASTNode {
    private final List<html_attributes> items = new ArrayList<>();
    private htmlElement parentElement;
public String parentid;
public String buttonid;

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

    public htmlElement getParentElement() {
        return parentElement;
    }

    public void setParentElement(htmlElement parentElement) {
        this.parentElement = parentElement;
    }

    public List<html_attributes> getItems() { return items; }
    public void add(html_attributes a) { if (a != null) items.add(a); }

    @Override
    public String generateHTML() {
   // System.out.println("number of kids is"+items.size());
        StringBuilder sb = new StringBuilder();
        for (html_attributes a : items) {
            a.setParentid(parentid);
           a.setButtonid(buttonid);
            String piece = a.generateHTML();
            if (!piece.isEmpty()) {
                if (sb.length() > 0) sb.append(" ");
                sb.append(piece);
            }
        }
        return sb.toString();
    }

    @Override
    public String generateJS() {

        StringBuilder sb = new StringBuilder();
        for (html_attributes a : items) {
            a.setParentElement(this.parentElement);
            sb.append(a.generateJS());
        }

        return sb.toString();
    }

    public ngfor findNgfor() {
        for (html_attributes a : items) {
            if (a.getNgfor() != null) return a.getNgfor();
        }
        return null;
    }

    public ngif findNgif() {
        for (html_attributes a : items) {
            if (a.getNgif() != null) return a.getNgif();
        }
        return null;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("\n html_attributes_list{");
        for (html_attributes a : items) sb.append("\n").append(a);
        sb.append("\n}");
        return sb.toString();
    }
}
