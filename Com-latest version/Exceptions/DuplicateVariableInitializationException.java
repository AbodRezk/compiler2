package Exceptions;

import Classes.SymbolTableNode;

public class DuplicateVariableInitializationException extends Exception {
    public DuplicateVariableInitializationException(SymbolTableNode node, SymbolTableNode result) {
        super("In line " + node.getLineNumber() + " the variable '" + node.getName() + "' has been initialized again in the line " + result.getLineNumber() + ".");
    }
}