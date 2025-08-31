package Exceptions;

import Classes.SymbolTableNode;

public class UninitializedVariableException extends Exception {
    public UninitializedVariableException(SymbolTableNode node) {
        super("In line " + node.getLineNumber() + " the variable '" + node.getName() + "' is not exists.");
    }
}