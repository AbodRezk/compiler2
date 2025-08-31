package gen;
import org.antlr.v4.runtime.tree.ParseTree;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;

import Classes.*;
import org.antlr.v4.runtime.ParserRuleContext;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Stack;

public class BaseVisitor extends MyParserBaseVisitor {
    public SymbolTable symbolTable = new SymbolTable();
    private int scopeId = 0;
    private final Stack<Scope> scopeStack = new Stack<>();
    private Scope currentScope = null;
    private String funParamProcedure;

    private void addScope() {
        currentScope = new Scope(scopeId++, currentScope);
        scopeStack.push(currentScope);
    }

    private void popScope() {
        scopeStack.pop();
        currentScope = scopeStack.peek();
    }

    @Override
    public ASTNode visitProject(MyParser.ProjectContext ctx) {

        Scope s0 = new Scope(scopeId++, currentScope);
        currentScope = s0;
        scopeStack.push(currentScope);

        root rootNode = new root();

        for (org.antlr.v4.runtime.tree.ParseTree child : ctx.children) {
            if (child instanceof MyParser.ImportsContext) {
                rootNode.getImportsList().add((imports) visit(child));
            } else if (child instanceof MyParser.Class_declarationContext) {
                rootNode.getClassDeclarationList().add((class_declaration) visit(child));
            } else if (child instanceof MyParser.StatementContext) {
                rootNode.getStatementList().add((statement) visit(child));
            } else if (child instanceof MyParser.ComponentContext) {
                rootNode.setComponent((component) visit(child));
            }else if (child instanceof MyParser.StoreDeclContext) {
                rootNode.setStoreDecl((storeDecl) visit(child));
            }


        }

        symbolTable.print();
        return rootNode;
    }


    @Override
    public ASTNode visitImports(MyParser.ImportsContext ctx) {
        imports imp = new imports();

        if (ctx.COMPONENT() != null) {
            imp.setComponents(ctx.COMPONENT().getText());
        }

        for (int i = 0; i < ctx.IDENTIFIER().size(); i++) {
            if (ctx.IDENTIFIER(i) != null) {
                imp.getIdentifiers().add(ctx.IDENTIFIER(i).getText());
            }
        }

        if (ctx.STRING() != null) {
            imp.setFrom(ctx.STRING().getText());
        }

        return imp;
    }


    @Override
    public ASTNode visitClass_declaration(MyParser.Class_declarationContext ctx) {
        addScope();

        class_declaration cd = new class_declaration();

        if (ctx.STRUCTURE() != null) cd.setStructure(ctx.STRUCTURE().getText());
        if (ctx.name != null) cd.setSn((structure_name) visit(ctx.name));

        for (org.antlr.v4.runtime.tree.ParseTree child : ctx.children) {
            if (child instanceof MyParser.ParametersContext) {
                cd.getParametersList().add((parameters) visit(child));
            } else if (child instanceof MyParser.Array_declarationContext) {
                cd.getArrayDeclarationList().add((array_declaration) visit(child));
            } else if (child instanceof MyParser.FunctionContext) {
                cd.getFunctionList().add((function) visit(child));
            } else if (child instanceof MyParser.Variable_statementContext) {
                cd.getVariableStatements().add((variable_statement) visit(child));
            } else if (child instanceof MyParser.Let_declarationContext) {
                cd.getLetDeclarations().add((let_declaration) visit(child));
            }
            else if (child instanceof MyParser.State_declarationContext) {
                cd.getStateDeclarations().add((state_declaration) visit(child));
            } else if (child instanceof MyParser.State_mutationContext) {
                cd.getStateMutations().add((state_mutation) visit(child));
            }
        }

        popScope();
        return cd;
    }



    @Override
    public ASTNode visitStructure_name(MyParser.Structure_nameContext ctx) {
        structure_name sn = new structure_name();
        sn.setIdentifier(ctx.IDENTIFIER().getText());
        return sn;
    }

    @Override
    public ASTNode visitParameters(MyParser.ParametersContext ctx) {
        parameters p = new parameters();

        if (ctx.name != null) {
            p.setIdentifier(ctx.name.getText());
            if (ctx.EQUAL() != null) {
                p.setEqual(ctx.EQUAL().getText());
            }
            if (ctx.COLON() != null) {
                p.setColon(ctx.COLON().getText());
            }
            p.setDt((data_type) visit(ctx.type));
            // System.out.println("PARAM FOUND: " + ctx.IDENTIFIER().getText());
            String name = ctx.name.getText();
            String DT = visit(ctx.type).toString();
            String line = String.valueOf(ctx.IDENTIFIER().getSymbol().getLine());
            symbolTable.add("Variable", new SymbolTableNode(currentScope, line, name, DT, "defined"));

        }

        return p;
    }

    @Override
    public ASTNode visitData_type(MyParser.Data_typeContext ctx) {
        data_type dt = new data_type();

        if (ctx.STRING_WORD() != null) {
            dt.setDt(ctx.STRING_WORD().getText());
        } else if (ctx.NUMBER_WORD() != null) {
            dt.setDt(ctx.NUMBER_WORD().getText());
        } else if (ctx.BOOL_WORD() != null) {
            dt.setDt(ctx.BOOL_WORD().getText());
        } else if (ctx.type_id != null) {
            String typeName = ctx.type_id.getText();
            String line = String.valueOf(ctx.IDENTIFIER().getSymbol().getLine());
            if (ctx.OPEN_SQUARE() != null && ctx.CLOSE_SQUARE() != null) {
             //   SymbolTableNode node=new SymbolTableNode(null,line,typeName,null,null,"Array" );
               // symbolTable.add("Array",node);
                typeName += "[]";
            }
            dt.setDt(typeName);
        }

        return dt;
    }


    @Override
    public ASTNode visitArray_declaration(MyParser.Array_declarationContext ctx) {
        array_declaration ad = new array_declaration();

        array_name an = (array_name) visit(ctx.name);
        data_type datatype = (data_type) visit(ctx.type);
        ad.setArrayName(an);
        ad.setDt(datatype);

        if (ctx.items != null) {
            for (MyParser.Array_elementsContext item : ctx.items) {
                if (item != null) {
                    ad.getArrayElementsList().add((array_elements) visit(item));
                }
            }
        }


        String line = String.valueOf(ctx.COLON().getSymbol().getLine());
        String name = an.getArrayname();
        String DT = datatype.getDt();
        symbolTable.add("Array", new SymbolTableNode(currentScope, line, name, DT, "defined"));

        return ad;
    }

    @Override
    public ASTNode visitArray_name(MyParser.Array_nameContext ctx) {
        array_name an = new array_name();
        an.setArrayname(ctx.name.getText());
        return an;
    }


    @Override
    public ASTNode visitArray_elements(MyParser.Array_elementsContext ctx) {
        array_elements ae = new array_elements();
        if (ctx.array_literal() != null) {
            ae.setAl((array_literal) visit(ctx.array_literal()));
        }
        if (ctx.object_literal() != null) {
            ae.setOl((object_literal) visit(ctx.object_literal()));
        }
        if (ctx.array() != null) {
            ae.setA((array) visit(ctx.array()));
        }
        return ae;
    }


    @Override
    public ASTNode visitFunction(MyParser.FunctionContext ctx) {
        function f = new function();
        f.setFn((function_name) visit(ctx.function_name()));


        if (ctx.data_type() != null) {
            f.setReturnType((data_type) visit(ctx.data_type()));
        }

        String line = String.valueOf(ctx.function_name().start.getLine());
        String functionName = ctx.function_name().getText();

        String paramCount = ctx.fun_param() != null ? String.valueOf(ctx.fun_param().size()) : "0";

        if (ctx.function_body() != null) {

            f.setFb((function_body) visit(ctx.function_body()));

            SymbolTableNode funcNode = new SymbolTableNode(currentScope, line, functionName, paramCount, "defined");
            symbolTable.add("Function", funcNode);


            addScope();
            if (ctx.fun_param() != null) {
                for (MyParser.Fun_paramContext paramCtx : ctx.fun_param()) {
                    fun_param paramNode = (fun_param) visit(paramCtx);

                    String varName = paramNode.getName();
                    String varType = paramNode.getType() != null ? paramNode.getType() : "unknown";
                    SymbolTableNode paramSymbol = new SymbolTableNode(currentScope, line, varName, varType, "defined");
                    symbolTable.add("Variable", paramSymbol);

                    f.getFunParamList().add(paramNode);
                }
            }
            popScope();

        } else if (ctx.SEMICOLEN() != null) {

            if (functionName.contains(".")) {
                String[] parts = functionName.split("\\.");
                String objectName = parts[0];

                String methodName = parts[1];


                SymbolTableNode stateNode = symbolTable.lookup("State", objectName);
                if (stateNode != null) {

                    SymbolTableNode mutationNode = new SymbolTableNode(currentScope, line, objectName + "." + methodName, paramCount, "mutation");
                    symbolTable.add("StateMutation", mutationNode);
                } else {

                    SymbolTableNode funcNode = new SymbolTableNode(currentScope, line, functionName, paramCount, "used");
                    symbolTable.add("Function", funcNode);
                }
            } else {

                SymbolTableNode funcNode = new SymbolTableNode(currentScope, line, functionName, paramCount, "used");
                symbolTable.add("Function", funcNode);
            }

            if (ctx.fun_param() != null) {
                for (MyParser.Fun_paramContext paramCtx : ctx.fun_param()) {
                    f.getFunParamList().add((fun_param) visit(paramCtx));
                }
            }
        }

        return f;
    }






    @Override
    public ASTNode visitFunction_name(MyParser.Function_nameContext ctx) {
        function_name fn = new function_name();
        fn.setName(ctx.name.getText());
        //symbolTable.add("Function Name",ctx.IDENTIFIER().getText());
        return fn;
    }

    @Override
    public ASTNode visitFun_param(MyParser.Fun_paramContext ctx) {
        fun_param fp = new fun_param();


        fp.setName(ctx.name.getText());


        if (ctx.type != null) {
            fp.setType(ctx.type.getText());
        }

        return fp;
    }



    @Override
    public ASTNode visitFunction_body(MyParser.Function_bodyContext ctx) {
        function_body fb = new function_body();
        addScope();


        if (ctx.stmts != null) {
            for (MyParser.StatementContext stmtCtx : ctx.stmts) {
                fb.getStatementList().add((statement) visit(stmtCtx));
            }
        }

        popScope();
        return fb;
    }


    @Override
    public ASTNode visitLet_declaration(MyParser.Let_declarationContext ctx) {
        let_declaration ld = new let_declaration();


        ld.setName(ctx.name.getText());


        if (ctx.type != null) {
            ld.setType((data_type) visit(ctx.type));
        }


        if (ctx.value() != null) {
            ld.setValue((values) visit(ctx.value()));
        }


        String line = String.valueOf(ctx.IDENTIFIER().getSymbol().getLine());
        String name = ctx.IDENTIFIER().getText();

        String dt = (ld.getType() != null) ? ld.getType().getDt() : "unknown";
        if (ld.getValue() != null && ld.getType() == null) {

            dt = inferDataType(ld.getValue());
        }
if(ctx.data_type()!=null){
    if(ctx.data_type().OPEN_SQUARE()!=null){
        SymbolTableNode node=new SymbolTableNode(currentScope,line,ctx.name.getText(),"Array",null,"Array");
        symbolTable.add("Array",node);
    }
}

        String procedure = "defined";

        SymbolTableNode node = new SymbolTableNode(currentScope, line, name, dt, procedure);
        Duplication duplication=new Duplication(currentScope,name,procedure);
        symbolTable.add("Variable", duplication);
        symbolTable.add("State", node);
        symbolTable.add("Variable", node);


        if (ld.getValue() != null && ld.getValue().getAl() != null) {
            array_literal arr = ld.getValue().getAl();
            List<Object> items = new ArrayList<>();

            for (values val : arr.getValuesList()) {
                if (val.getOl() != null) {
                    items.add(val.getOl());
                } else if (val.getNum() != null) {
                    items.add(val.getNum());
                } else if (val.getString() != null) {
                    items.add(val.getString());
                } else if (val.getBool() != null) {
                    items.add(val.getBool());
                }
            }


            RuntimeDataStore.add(name, items);
        }

        return ld;
    }






    @Override
    public ASTNode visitAssignment_statement(MyParser.Assignment_statementContext ctx) {
        assignment_statement as = new assignment_statement();

        if (ctx.variable() != null) {
            as.setVariable((variables) visit(ctx.variable()));
        }
        if (ctx.expr() != null) {
            as.setValue((expr) visit(ctx.expr()));
        }

        return as;
    }


    @Override
    public ASTNode visitStatement(MyParser.StatementContext ctx) {
        statement stmt = new statement();

        if (ctx.variable_statement() != null) {
            stmt.setVariableStatement((variable_statement) visit(ctx.variable_statement()));
        }
        else if (ctx.let_declaration() != null) {
            stmt.setLetDeclaration((let_declaration) visit(ctx.let_declaration()));
        }
        else if (ctx.assignment_statement() != null) {
            stmt.setAssignmentStatement((assignment_statement) visit(ctx.assignment_statement()));
        }
        else if (ctx.function() != null) {
            stmt.setFunction((function) visit(ctx.function()));
        }
        else if (ctx.condition_statement() != null) {
            stmt.setConditionStatement((condition_statement) visit(ctx.condition_statement()));
        }
        else if (ctx.return_statement() != null) {
            stmt.setReturnStatement((return_statement) visit(ctx.return_statement()));
        }
        else if (ctx.expression_statement() != null) {
            stmt.setExpressionStatement((expression_statement) visit(ctx.expression_statement()));
        }

        return stmt;
    }

    @Override
    public ASTNode visitArrow_param(MyParser.Arrow_paramContext ctx) {
        arrow_param param = new arrow_param();

        if (!ctx.IDENTIFIER().isEmpty()) {
            param.setIdentifier(ctx.IDENTIFIER(0).getText());
        }

        if (ctx.QOUSTION_MARK() != null) {
            param.setOptional(true);
        }

        if (ctx.COLON() != null && ctx.IDENTIFIER().size() > 1) {
            param.setType(ctx.IDENTIFIER(1).getText());
        }

        return param;
    }

    @Override
    public ASTNode visitVariable_statement(MyParser.Variable_statementContext ctx) {
        variable_statement vs = new variable_statement();

        if (ctx.variable() != null) {

            variables varNode = (variables) visit(ctx.variable());
            vs.setVariable(varNode);


            String varName = null;
            if (!varNode.getIdentifiersList().isEmpty()) {
                varName = varNode.getIdentifiersList().get(0);
            } else {
                varName = varNode.getIdentifier();
            }

            SymbolTableNode stateNode = symbolTable.lookup("State", varName);
            if (stateNode != null) {

                values valNode = null;
                if (ctx.value() != null) {
                    valNode = (values) visit(ctx.value());
                }
                vs.setValue(valNode);


                String data = "uninitialized";
                if (valNode != null) {
                    if (valNode.getNum() != null) data = "number";
                    else if (valNode.getString() != null) data = "string";
                    else if (valNode.getBool() != null) data = "boolean";
                    else if (valNode.getVariable() != null) data = "variable";
                    else if (valNode.getMethod() != null) data = "method";
                    else if (valNode.getAl() != null) data = "array_literal";
                    else if (valNode.getOl() != null) data = "object_literal";
                    else if (valNode.getA() != null) data = "array";
                    else if (valNode.getAf() != null) data = "arrow_function";
                    else if (valNode.isUndefined()) data = "undefined";
                }


                String line = String.valueOf(ctx.getStart().getLine());
                SymbolTableNode mutationNode = new SymbolTableNode(
                        currentScope,
                        line,
                        varName,
                        data,
                        "mutation"
                );
                symbolTable.add("StateMutation", mutationNode);
            } else {

                if (ctx.value() != null) {
                    vs.setValue((values) visit(ctx.value()));
                }
            }
        }

        return vs;
    }




    /*
     */

    @Override
    public ASTNode visitVariable(MyParser.VariableContext ctx) {
        variables v = new variables();


        if (ctx.navigation_statement() != null) {
            v.setNavStatement((navigation_statement) visit(ctx.navigation_statement()));
        }

        else if (ctx.THIS() != null) {
            v.setThisReference(true);


            for (int i = 0; i < ctx.IDENTIFIER().size(); i++) {
                v.getIdentifiersList().add(ctx.IDENTIFIER(i).getText());
            }
        }

        else if (ctx.IDENTIFIER(0) != null) {
            List<String> parts = new ArrayList<>();
            parts.add(ctx.IDENTIFIER(0).getText());


            if (ctx.IDENTIFIER().size() > 1) {
                for (int i = 1; i < ctx.IDENTIFIER().size(); i++) {
                    parts.add(ctx.IDENTIFIER(i).getText());
                }
            }

            v.setIdentifiersList(parts);
            v.setIdentifier(null);


            if (ctx.value() != null) {
                for (MyParser.ValueContext valCtx : ctx.value()) {
                    if (valCtx != null) {
                        v.getValuesList().add((values) visit(valCtx));
                    }
                }
            }
        }

        return v;
    }


    @Override
    public ASTNode visitValue(MyParser.ValueContext ctx) {
        values val = new values();

        if (ctx.variable() != null) {
            val.setVariable((variables) visit(ctx.variable()));
        }
        if (ctx.NUMBER() != null) {
            val.setNum(ctx.NUMBER().getText());
        }
        if (ctx.STRING() != null) {

            String raw = ctx.STRING().getText();
            val.setString(raw.substring(1, raw.length() - 1));
        }
        if (ctx.BOOL() != null) {
            val.setBool(ctx.BOOL().getText());
        }
        if (ctx.method() != null) {
            val.setMethod((methods) visit(ctx.method()));
        }
        if (ctx.array_literal() != null) {
            val.setAl((array_literal) visit(ctx.array_literal()));
        }
        if (ctx.object_literal() != null) {
            val.setOl((object_literal) visit(ctx.object_literal()));
        }
        if (ctx.array() != null) {
            val.setA((array) visit(ctx.array()));
        }
        if (ctx.arrowFunction() != null) {
            val.setAf((arrowFunction) visit(ctx.arrowFunction()));
        }
        if (ctx.UNDEFINED() != null) {
            val.setUndefined(true);
        }

        return val;
    }




    @Override
    public ASTNode visitMethod(MyParser.MethodContext ctx) {
        methods m = new methods();

        if (ctx.variable() != null) {
            m.setFn((variables) visit(ctx.variable()));
        }

        if (ctx.value() != null) {
            for (MyParser.ValueContext valCtx : ctx.value()) {
                if (valCtx != null) {
                    m.getFunParamList().add((values) visit(valCtx));
                }
            }
        }

        String line = String.valueOf(ctx.getStart().getLine());
        String fullName = ctx.variable() != null ? ctx.variable().getText() : "";
        String data = ctx.value() != null ? String.valueOf(ctx.value().size()) : "0";


        if (fullName.contains(".")) {
            String[] parts = fullName.split("\\.");
            String objectName = parts[0];
            String methodName = parts[1];

            SymbolTableNode stateNode = symbolTable.lookup("State", objectName);
            if (stateNode != null) {

                SymbolTableNode mutationNode = new SymbolTableNode(currentScope, line, objectName + "." + methodName, data, "mutation");
                symbolTable.add("StateMutation", mutationNode);
            } else {

                SymbolTableNode node = new SymbolTableNode(currentScope, line, fullName, data, "used");
                symbolTable.add("Function", node);
            }
        } else {

            SymbolTableNode node = new SymbolTableNode(currentScope, line, fullName, data, "used");
            symbolTable.add("Function", node);
        }

        return m;
    }



    @Override
    public ASTNode visitArray_literal(MyParser.Array_literalContext ctx) {
        array_literal al = new array_literal();


        for (int i = 0; i < ctx.vals.size(); i++) {
            MyParser.ValueContext valCtx = ctx.vals.get(i);
            if (valCtx != null) {


                values valNode = (values) visit(valCtx);


                al.getValuesList().add(valNode);
            }
        }

        return al;
    }



    @Override
    public ASTNode visitObject_literal(MyParser.Object_literalContext ctx) {
        object_literal ol = new object_literal();

        for (int i = 0; i < ctx.IDENTIFIER().size(); i++) {
            ol.getIdList().add(ctx.IDENTIFIER(i).getText());
        }
        for (int i = 0; i < ctx.value().size(); i++) {
            ol.getValuesList().add((values) visit(ctx.value(i)));
        }

        return ol;
    }

    @Override
    public ASTNode visitArray(MyParser.ArrayContext ctx) {

        array a = new array();
        for (int i = 0; i < ctx.STRING().size(); i++) {
            if (ctx.STRING(i) != null) {
                a.getElementsList().add(ctx.STRING(i).getText());
               /* row.setType("String");
                row.setValue(ctx.STRING(i).toString());
                symbolTable.getRows().add(row);*/
            }
        }
        for (int i = 0; i < ctx.NUMBER().size(); i++) {
            if (ctx.NUMBER(i) != null) {
                a.getElementsList().add(ctx.NUMBER(i).getText());
               /* row.setType("Number");
                row.setValue(ctx.NUMBER(i).toString());
                symbolTable.getRows().add(row);*/
            }
        }
        for (int i = 0; i < ctx.BOOL().size(); i++) {
            if (ctx.BOOL(i) != null) {
                a.getElementsList().add(ctx.BOOL(i).getText());
              /*  row.setType("Bool");
                row.setValue(ctx.BOOL(i).toString());
                symbolTable.getRows().add(row);*/
            }
        }
        for (int i = 0; i < ctx.IDENTIFIER().size(); i++) {
            if (ctx.IDENTIFIER(i) != null) {
                //     Row row1=new Row();
                a.getElementsList().add(ctx.IDENTIFIER(i).getText());
               /* row1.setType("Identifier");
                row1.setValue(ctx.IDENTIFIER(i).toString());
                symbolTable.getRows().add(row1);*/
            }
        }

        return a;
    }

    @Override
    public ASTNode visitCondition_statement(MyParser.Condition_statementContext ctx) {
        condition_statement cs = new condition_statement();

        if (ctx.if_() != null) {
            cs.setIf1((if1) visit(ctx.if_()));
        }

        for (MyParser.ElseContext elseCtx : ctx.else_()) {
            cs.getElse1List().add((else1) visit(elseCtx));
        }

        return cs;
    }

    @Override
    public ASTNode visitArrowFunction(MyParser.ArrowFunctionContext ctx) {
        arrowFunction af = new arrowFunction();


        if (ctx.arrowParamList() != null) {
            af.setParams((arrowParamList) visit(ctx.arrowParamList()));
        }


        if (ctx.arrowBody() != null) {
            af.setBody((arrowBody) visit(ctx.arrowBody()));
        }

        return af;
    }

    @Override
    public ASTNode visitArrowParamList(MyParser.ArrowParamListContext ctx) {
        arrowParamList apl = new arrowParamList();

        for (MyParser.Arrow_paramContext apCtx : ctx.arrow_param()) {
            arrow_param param = (arrow_param) visit(apCtx);
            apl.addParameter(param);
        }

        return apl;
    }



    @Override
    public ASTNode visitExpr(MyParser.ExprContext ctx) {
        expr exprNode = new expr();

        if (ctx.getChildCount() == 3 && ctx.expr().size() == 2) {
            exprNode.setLeft((expr) visit(ctx.expr(0)));
            exprNode.setRight((expr) visit(ctx.expr(1)));


            if (ctx.PLUS() != null) exprNode.setOperator("+");
            else if (ctx.MINUS() != null) exprNode.setOperator("-");
            else if (ctx.STAR() != null) exprNode.setOperator("*");
            else if (ctx.SLASH() != null) exprNode.setOperator("/");
            else if (ctx.STRICT_EQ() != null) exprNode.setOperator("===");
            else if (ctx.EQ() != null) exprNode.setOperator("==");
            else if (ctx.NOT_EQ() != null) exprNode.setOperator("!=");
        }


        else if (ctx.getChildCount() == 5 && ctx.expr().size() == 3) {
            exprNode.setLeft((expr) visit(ctx.expr(0)));
            exprNode.setOperator("?");
            exprNode.setMiddle((expr) visit(ctx.expr(1)));
            exprNode.setRight((expr) visit(ctx.expr(2)));
        }


        else if (ctx.value() != null) {
            exprNode.setValue((values) visit(ctx.value()));
        }

        return exprNode;
    }




    @Override
    public ASTNode visitArrowBody(MyParser.ArrowBodyContext ctx) {
        arrowBody ab = new arrowBody();

        if (ctx.expression() != null) {
            ab.setExpr((expression) visit(ctx.expression()));
        }
        if (ctx.function_body() != null) {
            ab.setBlock((function_body) visit(ctx.function_body()));
        }

        return ab;
    }



    @Override
    public ASTNode visitExpression(MyParser.ExpressionContext ctx) {
        expression exprNode = new expression();

        if (ctx.variable() != null && ctx.expr() != null) {
            exprNode.setVariable((variables) visit(ctx.variable()));
            exprNode.setEqual(ctx.EQUAL().getText());
            exprNode.setValue((expr) visit(ctx.expr()));
        }

        else if (ctx.expr() != null) {
            exprNode.setValue((expr) visit(ctx.expr()));
        }

        return exprNode;
    }



    @Override
    public ASTNode visitExpression_statement(MyParser.Expression_statementContext ctx) {
        expression_statement es = new expression_statement();

        if (ctx.expression() != null) {
            es.setExpr((expression) visit(ctx.expression()));
        }

        return es;
    }




    @Override
    public leftOperation visitLeftOperations(MyParser.LeftOperationsContext ctx) {
        // Row row=new Row();
        leftOperation lo = new leftOperation();
        if (ctx.NOT() != null) {
            lo.setOp(ctx.NOT().getText());
           /* row.setType("Left Operation");
            row.setValue(ctx.NOT().toString());
            symbolTable.getRows().add(row);*/
        }
        if (ctx.MINUS(0) != null) {
            lo.setOp(ctx.MINUS(0).getText());
           /* row.setType("Left Operation");
            row.setValue(ctx.MINUS(0).toString());
            symbolTable.getRows().add(row);*/
        }
        if (ctx.PLUS(0) != null) {
            lo.setOp(ctx.PLUS(0).getText());
          /*  row.setType("Left Operation");
            row.setValue(ctx.PLUS(0).toString());
            symbolTable.getRows().add(row);*/
        }
        if (ctx.PLUS(1) != null) {
            String p = ctx.PLUS(0).getText() +
                    ctx.PLUS(1).getText();


            lo.setOp(p);
          /*  row.setType("Left Operation");
            row.setValue(p.toString());
            symbolTable.getRows().add(row);*/
        }
        if (ctx.MINUS(1) != null) {
            String p = ctx.MINUS(0).getText() +
                    ctx.MINUS(1).getText();


            lo.setOp(p);
           /* row.setType("Left Operation");
            row.setValue(p.toString());
            symbolTable.getRows().add(row);*/
        }
        return lo;
    }

    @Override
    public rightOperation visitRightOperations(MyParser.RightOperationsContext ctx) {
        //Row row=new Row();
        rightOperation ro = new rightOperation();
        if (ctx.PLUS(0) != null) {
            String r = ctx.PLUS(0).getText() +
                    ctx.PLUS(1).getText();
            ro.setOp(r);
          /*  row.setType("Right Operation");
            row.setValue(r.toString());
            symbolTable.getRows().add(row);*/
        }
        if (ctx.MINUS(0) != null) {
            String r = ctx.MINUS(0).getText() +
                    ctx.MINUS(1).getText();
            ro.setOp(r);
          /*  row.setType("Right Operation");
            row.setValue(r.toString());
            symbolTable.getRows().add(row);*/
        }
        return ro;
    }

    @Override
    public fullOperation visitFullOperation(MyParser.FullOperationContext ctx) {
        //   Row row=new Row();
        fullOperation fo = new fullOperation();
        if (ctx.AND() != null) {
            fo.setOp(ctx.AND().getText());
          /*  row.setType("Full Operation");
            row.setValue(ctx.AND().getText());
            symbolTable.getRows().add(row);*/
        }
        if (ctx.OR() != null) {
            fo.setOp(ctx.OR().getText());
          /*  row.setType("Full Operation");
            row.setValue(ctx.OR().getText());
            symbolTable.getRows().add(row);*/
        }
        if (ctx.operators() != null) {
            fo.setOperator(visitOperators(ctx.operators()));
        }
        if (ctx.comparator() != null) {
            fo.setCo(visitComparator(ctx.comparator()));
        }
        return fo;
    }

    @Override
    public operators visitOperators(MyParser.OperatorsContext ctx) {
        // Row row=new Row();

        operators o = new operators();
        if (ctx.MULTI() != null) {
            o.setOp(ctx.MULTI().getText());
         /*   row.setType("Operator");
            row.setValue(ctx.MULTI().getText());
            symbolTable.getRows().add(row);*/
        }
        if (ctx.DIV() != null) {
            o.setOp(ctx.DIV().getText());
           /* row.setType("Operator");
            row.setValue(ctx.DIV().getText());
            symbolTable.getRows().add(row);*/
        }
        if (ctx.MOD() != null) {
            o.setOp(ctx.MOD().getText());
        }
        if (ctx.PLUS() != null) {
            o.setOp(ctx.PLUS().getText());
        }
        if (ctx.MINUS() != null) {
            o.setOp(ctx.MINUS().getText());

        }
        return o;
    }

    @Override
    public comparator visitComparator(MyParser.ComparatorContext ctx) {

        comparator c = new comparator();
        if (ctx.BIGGER() != null) {
            if (ctx.EQUAL(0) != null) {
                c.setComp(ctx.BIGGER().getText());
                c.setEq(ctx.EQUAL(0).getText());
                StringBuilder s = new StringBuilder();
                s.append(ctx.BIGGER().getText());

                s.append(ctx.EQUAL(0).getText());

            } else {
            }
        }
        if (ctx.SMALLER() != null) {
            if (ctx.EQUAL(0) != null) {
                c.setComp(ctx.SMALLER().getText());
                c.setEq(ctx.EQUAL(0).getText());
                StringBuilder s = new StringBuilder();
                s.append(ctx.SMALLER().getText());

                s.append(ctx.EQUAL(0).getText());


            } else {
            }
        }
        if (ctx.NOT() != null) {
            if (ctx.EQUAL(1) != null) {

                String s = ctx.NOT().getText() +
                        ctx.EQUAL(0).getText();
                c.setComp(s);
                c.setEq(ctx.EQUAL(1).getText());
                StringBuilder sb = new StringBuilder();
                sb.append(ctx.NOT().getText());
                sb.append(ctx.EQUAL(0).getText());

                sb.append(ctx.EQUAL(1).getText());

            } else {

                String s = ctx.NOT().getText() +
                        ctx.EQUAL(0).getText();
                c.setComp(s);
                StringBuilder sb = new StringBuilder();
                sb.append(ctx.NOT().getText());
                sb.append(ctx.EQUAL(0).getText());
            }
        }
        if (ctx.EQUAL(0) != null) {
            if (ctx.EQUAL(1) != null) {
                if (ctx.NOT() == null) {
                    if (ctx.EQUAL(2) != null) {

                        String s = ctx.EQUAL(0).getText() +
                                ctx.EQUAL(1).getText();

                        c.setComp(s);
                        c.setEq(ctx.EQUAL(2).getText());
                        StringBuilder sb = new StringBuilder();
                        sb.append(ctx.EQUAL(0).getText());
                        sb.append(ctx.EQUAL(1).getText());
                        sb.append(ctx.EQUAL(2).getText());

                    } else {
                        c.setComp(ctx.EQUAL(0).getText());
                        c.setEq(ctx.EQUAL(1).getText());

                        StringBuilder sb = new StringBuilder();
                        sb.append(ctx.EQUAL(0).getText());
                        sb.append(ctx.EQUAL(1).getText());

                    }
                }
            }
        }

        return c;
    }

    @Override
    public ASTNode visitIf(MyParser.IfContext ctx) {
        if1 f = new if1();
        f.setIf1(ctx.IF().getText());
        f.setE((expression) visit(ctx.expression()));
        addScope();
        for (int i = 0; i < ctx.statement().size(); i++) {
            if (ctx.statement(i) != null) {
                f.getStatementList().add((statement) visit(ctx.statement(i)));

            }
        }
        popScope();
        return f;
    }

    @Override
    public ASTNode visitElse(MyParser.ElseContext ctx) {
        else1 e = new else1();
        e.setElse1(ctx.ELSE().getText());
        addScope();
        if (ctx.expression() != null) {
            e.setE((expression) visit(ctx.expression()));
        }
        for (int i = 0; i < ctx.statement().size(); i++) {
            if (ctx.statement(i) != null) {
                e.getStatementList().add((statement) visit(ctx.statement(i)));

            }
        }
        popScope();
        return e;
    }

    @Override
    public ASTNode visitReturn_statement(MyParser.Return_statementContext ctx) {
        return_statement r = new return_statement();
        r.setRe(ctx.RETURN().getText());

        if (ctx.expression() != null) {
            ASTNode exprNode = (ASTNode) visit(ctx.expression());
            r.setExpression(exprNode);
        }

        return r;
    }





    @Override
    public ASTNode visitComponent(MyParser.ComponentContext ctx) {
        component c = new component();


        if (ctx.AT() != null && ctx.COMPONENT() != null) {
            String sb = ctx.AT().getText() + ctx.COMPONENT().getText();
            c.setAT(sb);
        }


        if (ctx.comp_attributes() != null) {
            c.setCa((comp_attributes) visit(ctx.comp_attributes()));
        }


        for (int i = 0; i < ctx.class_declaration().size(); i++) {
            if (ctx.class_declaration(i) != null) {


                Scope classScope = new Scope(scopeId++, currentScope);
                currentScope = classScope;
                scopeStack.push(currentScope);

                class_declaration cls = (class_declaration) visit(ctx.class_declaration(i));
                c.getClassDeclarationListList().add(cls);


                scopeStack.pop();
                currentScope = currentScope.getParent();
            }
        }

        return c;
    }


    @Override
    public ASTNode visitComp_attributes(MyParser.Comp_attributesContext ctx) {
        comp_attributes ca = new comp_attributes();
        ca.setS((selector) visit(ctx.selector()));
        ca.setT((template) visit(ctx.template()));
        return ca;
    }

    @Override
    public ASTNode visitSelector(MyParser.SelectorContext ctx) {
        selector s = new selector();
        String sb = ctx.SELECTOR().getText() +
                " " +
                ctx.COLON().getText() +
                " " +
                ctx.STRING().getText();
        s.setS(sb);

        return s;
    }

    @Override
    public ASTNode visitTemplate(MyParser.TemplateContext ctx) {

        template t = new template();
        t.setS(ctx.TEMPLATE().getText());
        if (ctx.html() != null) {
            t.setHtml((html) visit(ctx.html()));
        }


        return t;
    }

    @Override
    public ASTNode visitHtml(MyParser.HtmlContext ctx) {
        html h = new html();
        for (MyParser.ElementsContext elCtx : ctx.elements()) {
            if (elCtx != null) {
                h.getElementsList().add((elements) visit(elCtx));
            }
        }
        return h;
    }


    @Override
    public ASTNode visitElements(MyParser.ElementsContext ctx) {
        elements e = new elements();
        if (ctx.htmlElement() != null) {
            e.setHe((htmlElement) visit(ctx.htmlElement()));
        }
        if (ctx.htmlChardata() != null) {
            e.setHcd((htmlChartData) visit(ctx.htmlChardata()));
        }
        return e;
    }



        private BlockTable blockTable = new BlockTable();
        private int currentLine = 0;

    @Override
    public ASTNode visitHtmlElement(MyParser.HtmlElementContext ctx) {
        currentLine++;

        htmlElement he = new htmlElement();


         he.setTagName(ctx.IDENTIFIER(0).getText());

        if ("div".equalsIgnoreCase(he.getTagName())) {
            int blockId = blockTable.startBlock(currentLine);
            he.setBlockID(blockId);
            he.setLineNumber(currentLine);
            System.out.println("Start <div> at line " + currentLine + " -> Block " + blockId);
        }

        if (ctx.html_attributes_list() != null) {
            he.setAttributesList((html_attributes_list) visit(ctx.html_attributes_list()));
        }

        boolean selfClosing = ctx.SLASH() != null && (ctx.elements() == null || ctx.elements().isEmpty());
        if (selfClosing) {
            he.setClosingTagName(he.getTagName());
            return he;
        }

        for (MyParser.ElementsContext childCtx : ctx.elements()) {
            elements child = (elements) visit(childCtx);
            he.getChildren().add(child);
        }

        if (ctx.IDENTIFIER().size() > 1) {
            he.setClosingTagName(ctx.IDENTIFIER(1).getText());
        } else {
            he.setClosingTagName(he.getTagName());
        }


        if ("/div".equalsIgnoreCase(ctx.getText()) || ctx.IDENTIFIER(1).getText().equals("div")) {

            he.setLineNumber(currentLine);

            blockTable.endBlock(he.getBlockID(), currentLine);
            System.out.println("End </div> at line " + currentLine + " -> Block " + he.getBlockID());

        }

        return he;
    }








    @Override
    public ASTNode visitHtmlChardata(MyParser.HtmlChardataContext ctx) {
        htmlChartData hcd = new htmlChartData();

        for (ParseTree child : ctx.children) {
            if (child instanceof MyParser.InterpolationContext) {
                hcd.addPart(visit(child));
            } else {
                String text = child.getText().trim();
                if (!text.isEmpty()) hcd.addPart(text);
            }
        }

        return hcd;
    }


    @Override
    public ASTNode visitHtml_attributes(MyParser.Html_attributesContext ctx) {
        html_attributes ha = new html_attributes();

        if (ctx.event() != null) {
            ha.setEvent((event) visit(ctx.event()));
        }
        if (ctx.ngfor() != null) {
            ha.setNgfor((ngfor) visit(ctx.ngfor()));
        }
        if (ctx.ngif() != null) {
            ha.setNgif((ngif) visit(ctx.ngif()));
        }
        if (ctx.attributes() != null) {
            ha.setAttributes((attributes) visit(ctx.attributes()));
        }

        return ha;
    }

    @Override
    public ASTNode visitHtml_attributes_list(MyParser.Html_attributes_listContext ctx) {
        html_attributes_list listNode = new html_attributes_list();

        for (int i = 0; i < ctx.html_attributes().size(); i++) {
            html_attributes attr = (html_attributes) visit(ctx.html_attributes(i));
            listNode.add(attr);
        }

        return listNode;
    }
    @Override
    public ASTNode visitInterpolation(MyParser.InterpolationContext ctx) {
        interpolation in = new interpolation();


        if (ctx.parameter() != null) {
            in.setP((parameter) visit(ctx.parameter()));
        } else if (ctx.expr() != null) {
            in.setExpression((expr) visit(ctx.expr()));
        }

        if (ctx.pipe() != null) {
            in.setPi((pipe) visit(ctx.pipe()));
        }

        return in;
    }



    @Override
    public ASTNode visitParameter(MyParser.ParameterContext ctx) {
        parameter p = new parameter();

        for (int i = 0; i < ctx.IDENTIFIER().size(); i++) {
            p.addPart(ctx.IDENTIFIER(i).getText());
        }

        return p;
    }



    @Override
    public ASTNode visitPipe(MyParser.PipeContext ctx) {

        pipe p = new pipe();
        p.setWall(ctx.WALL().getText());

        p.setPn((pipe_names) visit(ctx.pipe_names()));
        for (int i = 0; i < ctx.value().size(); i++) {
            if (ctx.value(i) != null) {
                p.getValuesList().add((values) visit(ctx.value(i)));

            }
        }
        if (ctx.pipe_names() != null) {
            String name = ctx.pipe_names().getText();
            String line = String.valueOf(ctx.getStart().getLine());
            String data = "Pipe";
            String procedure = "used";

            SymbolTableNode node = new SymbolTableNode(currentScope, line, name, data, procedure);
            symbolTable.add("Pipe", node);
        }

        return p;
    }

    @Override
    public ASTNode visitPipe_names(MyParser.Pipe_namesContext ctx) {

        pipe_names pn = new pipe_names();
        if (ctx.IDENTIFIER() != null) {
            pn.setS(ctx.IDENTIFIER().getText());

        }
        if (ctx.DATE() != null) {
            pn.setS(ctx.DATE().getText());

        }
        if (ctx.UPPER_CASE() != null) {
            pn.setS(ctx.UPPER_CASE().getText());

        }
        if (ctx.LOWER_CASE() != null) {
            pn.setS(ctx.LOWER_CASE().getText());

        }
        if (ctx.TITLE_CASE() != null) {
            pn.setS(ctx.TITLE_CASE().getText());

        }
        if (ctx.CURRENCY() != null) {
            pn.setS(ctx.CURRENCY().getText());

        }
        if (ctx.DECIMAL() != null) {
            pn.setS(ctx.DECIMAL().getText());

        }
        if (ctx.PERCENT() != null) {
            pn.setS(ctx.PERCENT().getText());

        }
        if (ctx.JSON() != null) {
            pn.setS(ctx.JSON().getText());

        }
        return pn;
    }@Override
    public ASTNode visitState_declaration(MyParser.State_declarationContext ctx) {
        state_declaration sd = new state_declaration();

        if (ctx.IDENTIFIER() != null) {
            sd.setName(ctx.IDENTIFIER().getText());
        }

        if (ctx.data_type() != null) {
            sd.setType(ctx.data_type().getText());
        }

        if (ctx.value() != null) {
            sd.setInitialValue((values) visit(ctx.value()));
        } else if (sd.getType() != null && sd.getType().endsWith("[]")) {
            sd.setInitialValue(new array_literal());
        }

        sd.setMutable(true);

        String line = String.valueOf(ctx.getStart().getLine());
        String name = sd.getName();


        String data;
        if (sd.getInitialValue() == null) {
            data = "uninitialized";
        } else if (sd.getInitialValue() instanceof array_literal) {
            data = "array";
        } else if (sd.getInitialValue() instanceof values) {
            values v = (values) sd.getInitialValue();
            if (v.getString() != null) data = "string";
            else if (v.getNum() != null) data = "number";
            else if (v.getBool() != null) data = "boolean";
            else data = "value";
        } else {
            data = "unknown";
        }

        String procedure = "state-declaration";

        SymbolTableNode node = new SymbolTableNode(currentScope, line, name, data, procedure);
        symbolTable.add("State", node);

        return sd;
    }


    @Override
    public ASTNode visitNavigation_statement(MyParser.Navigation_statementContext ctx) {
        navigation_statement nav = new navigation_statement();

        if (ctx.IDENTIFIER() != null) {
            nav.setTarget(ctx.IDENTIFIER().getText());
        }

        String line = String.valueOf(ctx.getStart().getLine());
        SymbolTableNode node = new SymbolTableNode(currentScope, line, "navigation", nav.getTarget(), "navigation-statement");
        symbolTable.add("Navigation", node);

        return nav;
    }@Override
    public ASTNode visitState_mutation(MyParser.State_mutationContext ctx) {
        state_mutation sm = new state_mutation();

        int idCount = ctx.IDENTIFIER().size();
        String objectName = ctx.IDENTIFIER(0).getText();


        SymbolTableNode stateNode = symbolTable.lookup("State", objectName);
        boolean isState = stateNode != null;


        if (ctx.expression() != null && idCount == 1) {
            sm.setObjectName(objectName);
            sm.setExpression((expr) visit(ctx.expression()));

            if (isState) sm.setMutationType(MutationType.ASSIGN);
            else sm.setMutationType(MutationType.METHOD_CALL);
        }

        else if (ctx.expression() != null && idCount == 2) {
            sm.setObjectName(objectName);
            sm.setPropertyName(ctx.IDENTIFIER(1).getText());
            sm.setExpression((expr) visit(ctx.expression()));

            if (isState) sm.setMutationType(MutationType.OBJECT_PROPERTY_ASSIGN);
            else sm.setMutationType(MutationType.METHOD_CALL);
        }

        else if (idCount >= 3) {
            sm.setObjectName(objectName);
            sm.setPropertyName(ctx.IDENTIFIER(1).getText());
            sm.setMethodName(ctx.IDENTIFIER(2).getText());

            if (ctx.args() != null) {
                sm.setArguments((args) visit(ctx.args()));
            }

            if (isState) {
                switch (sm.getMethodName()) {
                    case "push":
                        sm.setMutationType(MutationType.ARRAY_PUSH);
                        break;
                    case "splice":
                        sm.setMutationType(MutationType.ARRAY_DELETE);
                        break;
                    default:
                        sm.setMutationType(MutationType.METHOD_CALL);
                }
            } else {
                sm.setMutationType(MutationType.METHOD_CALL);
            }
        }


        if (isState) {
            String line = String.valueOf(ctx.getStart().getLine());
            String procedure = "mutation(" + sm.getMutationType() + ")";
            SymbolTableNode mutationNode = new SymbolTableNode(currentScope, line, objectName, stateNode.getData(), procedure);
            symbolTable.add("State", mutationNode);
        }

        return sm;
    }


    @Override
    public ASTNode visitFunction_call(MyParser.Function_callContext ctx) {
        function_call fc = new function_call();

        fc.setFunctionName(ctx.IDENTIFIER().getText());

        if (ctx.args() != null) {
            fc.setArgs((args) visit(ctx.args()));
        }

        return fc;
    }

    @Override
    public ASTNode visitArgs(MyParser.ArgsContext ctx) {
        args a = new args();

        for (MyParser.ExprContext exprCtx : ctx.expr()) {
            a.addExpression((expr) visit(exprCtx));
        }

        return a;
    }

    @Override
    public ASTNode visitReactive_parameter(MyParser.Reactive_parameterContext ctx) {
        reactive_parameter rp = new reactive_parameter();


        rp.addPart(ctx.IDENTIFIER(0).getText());


        for (int i = 1; i < ctx.IDENTIFIER().size(); i++) {
            rp.addPart(ctx.IDENTIFIER(i).getText());
        }

        return rp;
    }

    @Override
    public ASTNode visitAttributes(MyParser.AttributesContext ctx) {
        attributes a = new attributes();
        a.setS1(ctx.IDENTIFIER().getText());
        if (ctx.STRING() != null) {
            a.setS2(ctx.STRING().getText());
        }
        if (ctx.value() != null) {
            a.setV((values) visit(ctx.value()));
        }
        return a;
    }

    @Override
    public ASTNode visitDircetive(MyParser.DircetiveContext ctx) {
        directive d = new directive();


        if (ctx.ngfor() != null) {
            ngfor ng = (ngfor) visit(ctx.ngfor());
            d.setNgfor(ng);


        }

        if (ctx.ngif() != null) {
            ngif ni = (ngif) visit(ctx.ngif());
            d.setNgif(ni);
        }

        return d;
    }






    @Override
    public ASTNode visitNgfor(MyParser.NgforContext ctx) {
        ngfor ng = new ngfor();


        if (ctx.expression() != null) {
            expression exprNode = (expression) visit(ctx.expression());
            ng.setExpression(exprNode);
          String letstatement=  exprNode.getValue().getValue().getString();
            if (letstatement.contains(" of ")) {
                String rhs = letstatement.split("\\s+of\\s+")[1].trim();
                int line=ctx.STAR().getSymbol().getLine();
         SymbolTableNode node=new SymbolTableNode(null,String.valueOf(line),"NgFor",rhs,null,"NgFor");
         symbolTable.add("NgFor",node);
            }

        }

        List<Integer> lines = new ArrayList<>();
        for (int i = ctx.getStart().getLine(); i <= ctx.getStop().getLine(); i++) {
            lines.add(i);
        }
        ng.setLineNumbers(lines);
        ng.setLineNumber(lines.get(0));

        int firstLine = lines.get(0);
        BlockTable.Block block = blockTable.getBlockForLine(firstLine);
        if (block != null) {
            ng.setBlockTable(blockTable);
            blockTable.addNode(block.blockId, ng, "ngfor", firstLine);
            ng.addBlockId(block.blockId);
          //  System.out.println("blockTable.getNodes()");
            System.out.println("ngFor lines " + lines + " registered in Block " + block.blockId);
        } else {
            System.out.println("ngFor lines " + lines + " not inside any block!");
        }

        return ng;
    }











    @Override
    public ASTNode visitNgif(MyParser.NgifContext ctx) {
        ngif ni = new ngif();

        if (ctx.expression() != null) {
            expression exprNode = (expression) visit(ctx.expression());
            ni.setExpression(exprNode);

            List<String> ids = collectIdentifiers(exprNode);
            for (String varName : ids) {
                SymbolTableNode stateNode = symbolTable.lookup("State", varName);
            }
        } else {
            ni.setExpression(null);
        }


        List<Integer> lines = new ArrayList<>();
        for (int i = ctx.getStart().getLine(); i <= ctx.getStop().getLine(); i++) {
            lines.add(i);
        }
        ni.setLineNumbers(lines);
       ni.setLineNumber(lines.get(0));
        int firstLine = lines.get(0);
        BlockTable.Block block = blockTable.getBlockForLine(firstLine);
        if (block != null) {
            ni.setBlockTable(blockTable);
            blockTable.addNode(block.blockId, ni, "ngif", firstLine);
            ni.addBlockId(block.blockId);
            System.out.println("ngIf lines " + lines + " registered in Block " + block.blockId);
        } else {
            System.out.println("  ngIf lines " + lines + " not inside any block!");
        }

        return ni;
    }



    private List<String> collectIdentifiers(ASTNode node) {
        List<String> ids = new ArrayList<>();
        if (node == null) return ids;

        if (node instanceof expression) {
            expression exprNode = (expression) node;
            if (exprNode.getVariable() != null) {
                ids.addAll(collectIdentifiers(exprNode.getVariable()));
            }
            if (exprNode.getValue() != null) {
                ids.addAll(collectIdentifiers(exprNode.getValue()));
            }
        }
        else if (node instanceof expr) {
            expr e = (expr) node;

            if (e.getValue() != null) {
                ids.addAll(collectIdentifiers(e.getValue()));
            }

            if ("?".equals(e.getOperator())) {

                if (e.getLeft() != null) ids.addAll(collectIdentifiers(e.getLeft()));
                if (e.getMiddle() != null) ids.addAll(collectIdentifiers(e.getMiddle()));
                if (e.getRight() != null) ids.addAll(collectIdentifiers(e.getRight()));
            } else {

                if (e.getLeft() != null) ids.addAll(collectIdentifiers(e.getLeft()));
                if (e.getRight() != null) ids.addAll(collectIdentifiers(e.getRight()));
            }
        }
        else if (node instanceof values) {
            values val = (values) node;

            if (val.getVariable() != null) {
                ids.addAll(collectIdentifiers(val.getVariable()));
            }
            if (val.getMethod() != null) {
                ids.addAll(collectIdentifiers(val.getMethod()));
            }
            if (val.getAl() != null) {
                ids.addAll(collectIdentifiers(val.getAl()));
            }
            if (val.getOl() != null) {
                ids.addAll(collectIdentifiers(val.getOl()));
            }
            if (val.getA() != null) {
                ids.addAll(collectIdentifiers(val.getA()));
            }
            if (val.getAf() != null) {
                ids.addAll(collectIdentifiers(val.getAf()));
            }
            if(val.getNum()!=null){
                ids.add(val.getNum());
            }  if(val.getString()!=null){
                ids.add(val.getString());
            }

        }
        else if (node instanceof variables) {
            variables v = (variables) node;

            if (v.getIdentifier() != null) {
                ids.add(v.getIdentifier());
            }
            if (v.getIdentifiersList() != null && !v.getIdentifiersList().isEmpty()) {
                ids.addAll(v.getIdentifiersList());
            }
            if (v.getValuesList() != null && !v.getValuesList().isEmpty()) {
                for (values subVal : v.getValuesList()) {
                    ids.addAll(collectIdentifiers(subVal));
                }
            }
            if (v.getNavStatement() != null) {
                ids.addAll(collectIdentifiers(v.getNavStatement()));
            }
        }


        List<String> normalized = new ArrayList<>();
        for (String id : ids) {
            if (id.contains("===") || id.contains("==") || id.contains("!=")) {

                String first = id.split("===|==|!=")[0].trim();

                if (first.contains(" ")) {
                    first = first.split("\\s+")[0];
                }
                normalized.add(first);
            } else {
                normalized.add(id);
            }
        }
        return normalized;

    }










    @Override
    public ASTNode visitEvent(MyParser.EventContext ctx) {
        event e = new event();

        e.setAttribute(ctx.IDENTIFIER().getText());

        if (ctx.STRING() != null) {
            String raw = ctx.STRING().getText();
            e.setStringValue(raw.substring(1, raw.length() - 1));
        } else if (ctx.navigation_statement() != null) {
            e.setNavigationStmt((navigation_statement) visit(ctx.navigation_statement()));
        } else if (ctx.function_call() != null) {
            e.setFunctionCall((function_call) visit(ctx.function_call()));
        }


        ASTNode exprNode = null;
        if (e.getFunctionCall() != null) exprNode = e.getFunctionCall();
        else if (e.getNavigationStmt() != null) exprNode = e.getNavigationStmt();

        if (exprNode instanceof state_mutation) {
            e.setTargetState(((state_mutation) exprNode).getObjectName());
        }

        return e;
    }



    private String inferDataType(values val) {
        if (val == null) return "unknown";
        if (val.getNum() != null) return "number";
        if (val.getString() != null) return "string";
        if (val.getBool() != null) return "boolean";
        if (val.getVariable() != null) return val.getVariable().toString();
        if (val.getMethod() != null) return "function";

        return "Unknown";
    }

    private String getAccurateLine(ParserRuleContext ctx) {

        return String.valueOf(ctx.getStart().getLine());
    }

    @Override
    public ASTNode visitStoreDecl(MyParser.StoreDeclContext ctx) {
        storeDecl store = new storeDecl();


        store.setName(ctx.IDENTIFIER().getText());

        if (ctx.stateBlock() != null) {
            store.setState((stateBlock) visit(ctx.stateBlock()));
        }

        if (ctx.actionsBlock() != null) {
            store.setActions((actionsBlock) visit(ctx.actionsBlock()));
        }

        if (ctx.reducerBlock() != null) {
            store.setReducer((reducerBlock) visit(ctx.reducerBlock()));
        }

        if (ctx.selectorsBlock() != null) {
            store.setSelectors((selectorsBlock) visit(ctx.selectorsBlock()));
        }

        return store;
    }
    @Override
    public ASTNode visitStateBlock(MyParser.StateBlockContext ctx) {
        stateBlock block = new stateBlock();

        if (ctx.stateVar() != null) {
            for (MyParser.StateVarContext varCtx : ctx.stateVar()) {
                stateVar varNode = (stateVar) visit(varCtx);
                block.addVariable(varNode);
            }
        }

        return block;
    }

    @Override
    public ASTNode visitStateVar(MyParser.StateVarContext ctx) {
        stateVar var = new stateVar();

        var.setIdentifier(ctx.IDENTIFIER().getText());

        if (ctx.getChild(1) != null) {
            var.setAssign(ctx.getChild(1).getText());
        }

        if (ctx.expr() != null) {
            var.setValue((expr) visit(ctx.expr()));
        }

        return var;
    }

    @Override
    public ASTNode visitActionsBlock(MyParser.ActionsBlockContext ctx) {
        actionsBlock block = new actionsBlock();

        if (ctx.actionDecl() != null) {
            for (MyParser.ActionDeclContext actionCtx : ctx.actionDecl()) {
                actionDecl actionNode = (actionDecl) visit(actionCtx);
                block.addAction(actionNode);
            }
        }

        return block;
    }

    @Override
    public ASTNode visitActionDecl(MyParser.ActionDeclContext ctx) {
        actionDecl action = new actionDecl();


        action.setIdentifier(ctx.IDENTIFIER().getText());


        if (ctx.function() != null) {
            action.setValue((ASTNode) visit(ctx.function()));
        } else if (ctx.arrowFunction() != null) {
            action.setValue((ASTNode) visit(ctx.arrowFunction()));
        }

        return action;
    }
    @Override
    public ASTNode visitReducerBlock(MyParser.ReducerBlockContext ctx) {
        reducerBlock block = new reducerBlock();

        if (ctx.reducerDecl() != null) {
            for (MyParser.ReducerDeclContext reducerCtx : ctx.reducerDecl()) {
                reducerDecl reducerNode = (reducerDecl) visit(reducerCtx);
                block.addReducer(reducerNode);
            }
        }

        return block;
    }

    @Override
    public ASTNode visitReducerDecl(MyParser.ReducerDeclContext ctx) {
        reducerDecl reducer = new reducerDecl();

        reducer.setIdentifier(ctx.IDENTIFIER().getText());

        if (ctx.function() != null) {
            reducer.setValue((ASTNode) visit(ctx.function()));
        } else if (ctx.arrowFunction() != null) {
            reducer.setValue((ASTNode) visit(ctx.arrowFunction()));
        }

        return reducer;
    }
    @Override
    public ASTNode visitSelectorsBlock(MyParser.SelectorsBlockContext ctx) {
        selectorsBlock block = new selectorsBlock();

        if (ctx.selectorDecl() != null) {
            for (MyParser.SelectorDeclContext selCtx : ctx.selectorDecl()) {
                selectorDecl selNode = (selectorDecl) visit(selCtx);
                block.addSelector(selNode);
            }
        }

        return block;
    }

    @Override
    public ASTNode visitSelectorDecl(MyParser.SelectorDeclContext ctx) {
        selectorDecl sel = new selectorDecl();

        sel.setIdentifier(ctx.IDENTIFIER().getText());

        if (ctx.function() != null) {
            sel.setValue((ASTNode) visit(ctx.function()));
        } else if (ctx.arrowFunction() != null) {
            sel.setValue((ASTNode) visit(ctx.arrowFunction()));
        }

        return sel;
    }



}
