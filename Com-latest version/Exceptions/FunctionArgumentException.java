package Exceptions;

import Classes.SymbolTableNode;

public class FunctionArgumentException extends Exception {
    public FunctionArgumentException(SymbolTableNode node, SymbolTableNode result) {
        super("In line " + node.getLineNumber() + " error in the number of argument to function '" + node.getName() + "' expected " + result.getData() + " arguments but found " + node.getData() + ".");
    }
}