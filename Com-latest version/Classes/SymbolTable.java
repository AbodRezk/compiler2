package Classes;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SymbolTable {
    Map<String, List<SymbolTableNode>> symbolTable;

    public SymbolTable() {
        symbolTable = new HashMap<>();
    }

    public void add(String category, SymbolTableNode node) {
        node.setCategory(category);
        if (!symbolTable.containsKey(category)) {
            symbolTable.put(category, new ArrayList<>());
        }
        symbolTable.get(category).add(node);
    }


    public void print() {
        System.out.println("Type\t\tScope\t\tLine\tName\t\tData\t\tProcedure");
        System.out.println("--------------------------------------------------------------");

        for (Map.Entry<String, List<SymbolTableNode>> entry : symbolTable.entrySet()) {
            List<SymbolTableNode> nodes = entry.getValue();

            for (SymbolTableNode node : nodes) {
                String category = node.getCategory() != null ? node.getCategory() : "Unknown";
                String scopeNumber = (node.getScope() != null) ? String.valueOf(node.getScope().getNumber()) : "null";
                String lineNumber = node.getLineNumber() != null ? node.getLineNumber() : "null";
                String name = node.getName() != null ? node.getName() : "null";
                String procedure = node.getProcedure() != null ? node.getProcedure() : "null";
                String dataFormatted = node.getData() != null ? node.getData().replaceAll("\\s+", " ") : "null";

                if ("State".equals(category)) {
                    System.out.printf("%-12s\t%-5s\t%-5s\t%-16s\t%-12s\n",
                            category,
                            scopeNumber,
                            lineNumber,
                            name,
                            procedure
                    );

                    if (!"null".equals(dataFormatted)) {
                        String[] lines = node.getData().split("\n");
                        for (String l : lines) {
                            System.out.println("  " + l);
                        }
                    }
                } else {
                    System.out.printf("%-12s\t%-5s\t%-5s\t%-16s\t%-25s\t%-12s\n",
                            category,
                            scopeNumber,
                            lineNumber,
                            name,
                            dataFormatted,
                            procedure
                    );
                }
            }
            System.out.println();
        }
    }




    public String lookupDataType(String category, String name) {
        List<SymbolTableNode> nodes = symbolTable.get(category);
        if (nodes != null) {
            for (SymbolTableNode node : nodes) {
                if (node.getName().equals(name) && node.getData() != null && !node.getData().isEmpty()) {
                    return node.getData();
                }
            }
        }
        return "Unknown";
    }
    public SymbolTableNode lookup(String category, String name) {
        List<SymbolTableNode> nodes = symbolTable.get(category);
        if (nodes != null) {
            for (SymbolTableNode node : nodes) {
                if (node.getName().equals(name)) {
                    return node;
                }
            }
        }
        return null;
    }


}
