package Exceptions;

import Classes.SymbolTableNode;

public class PipeNotFoundException extends Exception {
    public PipeNotFoundException(SymbolTableNode node) {
        super("In line " + node.getLineNumber() + " the pipe '" + node.getName() + "' is not exists.");
    }
}