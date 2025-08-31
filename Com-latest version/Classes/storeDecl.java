package Classes;

import java.util.ArrayList;
import java.util.List;

public class storeDecl extends ASTNode {
    private String name;
    private stateBlock state;
    private actionsBlock actions;
    private reducerBlock reducer;
    private selectorsBlock selectors;

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public stateBlock getState() { return state; }
    public void setState(stateBlock state) { this.state = state; }

    public actionsBlock getActions() { return actions; }
    public void setActions(actionsBlock actions) { this.actions = actions; }

    public reducerBlock getReducer() { return reducer; }
    public void setReducer(reducerBlock reducer) { this.reducer = reducer; }

    public selectorsBlock getSelectors() { return selectors; }
    public void setSelectors(selectorsBlock selectors) { this.selectors = selectors; }

    @Override
    public String generateHTML() {
        StringBuilder sb = new StringBuilder();
        sb.append("<!-- Store: ").append(name).append(" -->\n");
        if (state != null) sb.append(state.generateHTML()).append("\n");
        if (actions != null) sb.append(actions.generateHTML()).append("\n");
        if (reducer != null) sb.append(reducer.generateHTML()).append("\n");
        if (selectors != null) sb.append(selectors.generateHTML()).append("\n");
        return sb.toString();
    }

    @Override
    public String generateJS() {
        StringBuilder sb = new StringBuilder();
        sb.append("this.__stores['").append(name).append("']={");
        if (state != null) sb.append("state:").append(state.generateJS()).append(",");
        if (actions != null) sb.append("actions:").append(actions.generateJS()).append(",");
        if (reducer != null) sb.append("reducer:").append(reducer.generateJS()).append(",");
        if (selectors != null) sb.append("selectors:").append(selectors.generateJS()).append(",");

        if (sb.charAt(sb.length() - 1) == ',') sb.setLength(sb.length() - 1);
        sb.append("};");
        return sb.toString();
    }

    @Override
    public String generateCSS() {

        return "";
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("\nstore {");
        sb.append("\n  name: ").append(name);
        if (state != null) sb.append("\n  state: ").append(state);
        if (actions != null) sb.append("\n  actions: ").append(actions);
        if (reducer != null) sb.append("\n  reducer: ").append(reducer);
        if (selectors != null) sb.append("\n  selectors: ").append(selectors);
        sb.append("\n}");
        return sb.toString();
    }
}
