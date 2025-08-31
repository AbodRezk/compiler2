package Classes;

import Exceptions.*;
import java.time.LocalDateTime;
import java.util.*;

public class SemanticCheck {

    public Map<String, List<SymbolTableNode>> variableTable = new HashMap<>();
    public Map<String, List<SymbolTableNode>> functionTable = new HashMap<>();
    public Map<String, List<SymbolTableNode>> componentTable = new HashMap<>();
    public Map<String, List<SymbolTableNode>> pipeTable = new HashMap<>();
    public Map<String, List<SymbolTableNode>> ngforTable = new HashMap<>();
    public Map<String, List<SymbolTableNode>> arrayTable = new HashMap<>();

    public List<Exception> exceptions = new ArrayList<>();


    public SemanticCheck(Map<String, List<SymbolTableNode>> symbolTableMap) {
        if (symbolTableMap.containsKey("Variable")) variableTable.put("Variable", symbolTableMap.get("Variable"));
        if (symbolTableMap.containsKey("Function")) functionTable.put("Function", symbolTableMap.get("Function"));
        if (symbolTableMap.containsKey("Component")) componentTable.put("Component", symbolTableMap.get("Component"));
        if (symbolTableMap.containsKey("Pipe")) pipeTable.put("Pipe", symbolTableMap.get("Pipe"));
        if (symbolTableMap.containsKey("NgFor")) ngforTable.put("NgFor", symbolTableMap.get("NgFor"));
        if (symbolTableMap.containsKey("Array")) arrayTable.put("Array", symbolTableMap.get("Array"));

    }


    public boolean checkErrors() {
      //  checkUninitializedVariables();
        checkDuplicateVariables();
        checkFunctionNotFound();
        checkFunctionArguments();
        checkPipeNotFound();
        checkNgForArrays();

        if (exceptions.isEmpty()) return false;
        printLog();
        return true;
    }


 /*   private void checkUninitializedVariables() {
        if (!variableTable.containsKey("Variable")) return;
        for (SymbolTableNode node : variableTable.get("Variable")) {
            if (node.getProcedure().startsWith("used")) {
                if (!isVariableDefined(node)) {
                    exceptions.add(new UninitializedVariableException(node));
                }
            }
        }
    }*/

    private boolean isVariableDefined(SymbolTableNode node) {
        for (SymbolTableNode def : variableTable.get("Variable")) {
            if (def.getName().equals(node.getName()) && def.getProcedure().equals("defined")
                    && def.getScope() == node.getScope()) {
                return true;
            }
        }
        return false;
    }





    private void checkDuplicateVariables() {
        if (!variableTable.containsKey("Variable")) return;
        List<SymbolTableNode> list = variableTable.get("Variable");
        for (int i = 0; i < list.size(); i++) {
            for (int j = i + 1; j < list.size(); j++) {
                SymbolTableNode a = list.get(i), b = list.get(j);
                if (a.getName().equals(b.getName()) && a.getScope() == b.getScope()
                        && a.getProcedure().equals("defined") && b.getProcedure().equals("defined")) {
                    if(a.getLineNumber()!=null&&b.getLineNumber()!=null){exceptions.add(new DuplicateVariableInitializationException(a, b));}
                }
            }
        }
    }
    private void checkNgForArrays() {
        if (!ngforTable.containsKey("NgFor") || !arrayTable.containsKey("Array")) return;

        List<SymbolTableNode> ngforNodes = ngforTable.get("NgFor");
        List<SymbolTableNode> arrayNodes = arrayTable.get("Array");

        for (SymbolTableNode ng : ngforNodes) {
            String rhsName = ng.getData();
            boolean found = false;

            for (SymbolTableNode arr : arrayNodes) {
                if (rhsName.equals(arr.getName())) {
                    found = true;
                    break;
                }
            }

            if (!found) {
                exceptions.add(new NgForException(ng));
            }
        }
    }




    private void checkFunctionNotFound() {
        if (!functionTable.containsKey("Function")) return;
        for (SymbolTableNode node : functionTable.get("Function")) {
            if (node.getProcedure().startsWith("used") && !isFunctionDefined(node)) {
                exceptions.add(new FunctionNotFoundException(node));
            }
        }
    }

    private boolean isFunctionDefined(SymbolTableNode node) {

        if ("prompt".equals(node.getName()) || "parseFloat".equals(node.getName()) || "parseInt".equals(node.getName())) {
            return true;
        }

        for (SymbolTableNode def : functionTable.get("Function")) {
            if (def.getName().equals(node.getName()) && "defined".equals(def.getProcedure())
                    && def.getScope() == node.getScope()) {
                return true;
            }
        }
        return false;
    }


    private void checkFunctionArguments() {
        if (!functionTable.containsKey("Function")) return;
        for (SymbolTableNode node : functionTable.get("Function")) {
            if (node.getProcedure().startsWith("used")) {
                for (SymbolTableNode def : functionTable.get("Function")) {
                    if (def.getName().equals(node.getName()) && def.getProcedure().equals("defined")) {
                        if (!node.getData().equals(def.getData())) {
                            exceptions.add(new FunctionArgumentException(node, def));
                        }
                    }
                }
            }
        }
    }


    private void checkPipeNotFound() {
        if (!pipeTable.containsKey("Pipe")) return;
        List<SymbolTableNode> pipes = pipeTable.get("Pipe");
        List<String> allowed = Arrays.asList("date","uppercase","lowercase","titlecase","currency","percent","json");
        for (SymbolTableNode node : pipes) {
            if (!allowed.contains(node.getName())) {
                exceptions.add(new PipeNotFoundException(node));
            }
        }
    }

   /* private void checkComponentSelectorDuplicate() {
        if (!componentTable.containsKey("Component")) return;
        List<SymbolTableNode> components = componentTable.get("Component");
        Set<String> selectors = new HashSet<>();
        for (SymbolTableNode node : components) {
            if (!selectors.add(node.getName())) {
                exceptions.add(new DuplicateComponentSelectorException(node));
            }
        }
    }*/


    private void printLog() {
        for (Exception e : exceptions) {
            System.out.println(LocalDateTime.now() + ": " + e.toString());
        }
    }
}
