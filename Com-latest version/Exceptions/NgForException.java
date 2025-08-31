package Exceptions;

import Classes.ASTNode;
import Classes.SymbolTableNode;

public class NgForException extends Exception{
    public NgForException(SymbolTableNode node){
        super("ngfor exception at line "+node.getLineNumber()+" not an iterable variable");
    }
}
