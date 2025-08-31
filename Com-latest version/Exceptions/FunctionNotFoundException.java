package Exceptions;

import Classes.SymbolTableNode;

public class FunctionNotFoundException extends Exception {
    public FunctionNotFoundException(SymbolTableNode node) {
        super("In line " + node.getLineNumber() + " the function '" + node.getName() + "' is not exists.");
    }
}