// Generated from C:/Users/USER/Desktop/Com-latest-version/Com-latest version/output/production/Com-latest-version/MyParser.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link MyParser}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface MyParserVisitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link MyParser#project}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitProject(MyParser.ProjectContext ctx);
	/**
	 * Visit a parse tree produced by {@link MyParser#imports}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitImports(MyParser.ImportsContext ctx);
	/**
	 * Visit a parse tree produced by {@link MyParser#class_declaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitClass_declaration(MyParser.Class_declarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link MyParser#structure_name}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStructure_name(MyParser.Structure_nameContext ctx);
	/**
	 * Visit a parse tree produced by {@link MyParser#parameters}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitParameters(MyParser.ParametersContext ctx);
	/**
	 * Visit a parse tree produced by {@link MyParser#data_type}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitData_type(MyParser.Data_typeContext ctx);
	/**
	 * Visit a parse tree produced by {@link MyParser#array_declaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArray_declaration(MyParser.Array_declarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link MyParser#array_name}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArray_name(MyParser.Array_nameContext ctx);
	/**
	 * Visit a parse tree produced by {@link MyParser#array_elements}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArray_elements(MyParser.Array_elementsContext ctx);
	/**
	 * Visit a parse tree produced by {@link MyParser#function}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFunction(MyParser.FunctionContext ctx);
	/**
	 * Visit a parse tree produced by {@link MyParser#function_call}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFunction_call(MyParser.Function_callContext ctx);
	/**
	 * Visit a parse tree produced by {@link MyParser#function_name}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFunction_name(MyParser.Function_nameContext ctx);
	/**
	 * Visit a parse tree produced by {@link MyParser#fun_param}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFun_param(MyParser.Fun_paramContext ctx);
	/**
	 * Visit a parse tree produced by {@link MyParser#function_body}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFunction_body(MyParser.Function_bodyContext ctx);
	/**
	 * Visit a parse tree produced by {@link MyParser#let_declaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLet_declaration(MyParser.Let_declarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link MyParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStatement(MyParser.StatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link MyParser#variable_statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVariable_statement(MyParser.Variable_statementContext ctx);
	/**
	 * Visit a parse tree produced by {@link MyParser#assignment_statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAssignment_statement(MyParser.Assignment_statementContext ctx);
	/**
	 * Visit a parse tree produced by {@link MyParser#variable}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVariable(MyParser.VariableContext ctx);
	/**
	 * Visit a parse tree produced by {@link MyParser#value}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitValue(MyParser.ValueContext ctx);
	/**
	 * Visit a parse tree produced by {@link MyParser#method}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMethod(MyParser.MethodContext ctx);
	/**
	 * Visit a parse tree produced by {@link MyParser#array_literal}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArray_literal(MyParser.Array_literalContext ctx);
	/**
	 * Visit a parse tree produced by {@link MyParser#object_literal}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitObject_literal(MyParser.Object_literalContext ctx);
	/**
	 * Visit a parse tree produced by {@link MyParser#array}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArray(MyParser.ArrayContext ctx);
	/**
	 * Visit a parse tree produced by {@link MyParser#args}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArgs(MyParser.ArgsContext ctx);
	/**
	 * Visit a parse tree produced by {@link MyParser#condition_statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCondition_statement(MyParser.Condition_statementContext ctx);
	/**
	 * Visit a parse tree produced by {@link MyParser#expression_statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpression_statement(MyParser.Expression_statementContext ctx);
	/**
	 * Visit a parse tree produced by {@link MyParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpression(MyParser.ExpressionContext ctx);
	/**
	 * Visit a parse tree produced by {@link MyParser#expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpr(MyParser.ExprContext ctx);
	/**
	 * Visit a parse tree produced by {@link MyParser#arrowFunction}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArrowFunction(MyParser.ArrowFunctionContext ctx);
	/**
	 * Visit a parse tree produced by {@link MyParser#arrowParamList}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArrowParamList(MyParser.ArrowParamListContext ctx);
	/**
	 * Visit a parse tree produced by {@link MyParser#arrowBody}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArrowBody(MyParser.ArrowBodyContext ctx);
	/**
	 * Visit a parse tree produced by {@link MyParser#arrow_param}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArrow_param(MyParser.Arrow_paramContext ctx);
	/**
	 * Visit a parse tree produced by {@link MyParser#leftOperations}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLeftOperations(MyParser.LeftOperationsContext ctx);
	/**
	 * Visit a parse tree produced by {@link MyParser#rightOperations}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitRightOperations(MyParser.RightOperationsContext ctx);
	/**
	 * Visit a parse tree produced by {@link MyParser#fullOperation}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFullOperation(MyParser.FullOperationContext ctx);
	/**
	 * Visit a parse tree produced by {@link MyParser#operators}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitOperators(MyParser.OperatorsContext ctx);
	/**
	 * Visit a parse tree produced by {@link MyParser#comparator}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitComparator(MyParser.ComparatorContext ctx);
	/**
	 * Visit a parse tree produced by {@link MyParser#if}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIf(MyParser.IfContext ctx);
	/**
	 * Visit a parse tree produced by {@link MyParser#else}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitElse(MyParser.ElseContext ctx);
	/**
	 * Visit a parse tree produced by {@link MyParser#return_statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitReturn_statement(MyParser.Return_statementContext ctx);
	/**
	 * Visit a parse tree produced by {@link MyParser#component}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitComponent(MyParser.ComponentContext ctx);
	/**
	 * Visit a parse tree produced by {@link MyParser#comp_attributes}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitComp_attributes(MyParser.Comp_attributesContext ctx);
	/**
	 * Visit a parse tree produced by {@link MyParser#selector}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSelector(MyParser.SelectorContext ctx);
	/**
	 * Visit a parse tree produced by {@link MyParser#template}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTemplate(MyParser.TemplateContext ctx);
	/**
	 * Visit a parse tree produced by {@link MyParser#html}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitHtml(MyParser.HtmlContext ctx);
	/**
	 * Visit a parse tree produced by {@link MyParser#elements}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitElements(MyParser.ElementsContext ctx);
	/**
	 * Visit a parse tree produced by {@link MyParser#htmlElement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitHtmlElement(MyParser.HtmlElementContext ctx);
	/**
	 * Visit a parse tree produced by {@link MyParser#htmlChardata}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitHtmlChardata(MyParser.HtmlChardataContext ctx);
	/**
	 * Visit a parse tree produced by {@link MyParser#html_attributes}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitHtml_attributes(MyParser.Html_attributesContext ctx);
	/**
	 * Visit a parse tree produced by {@link MyParser#html_attributes_list}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitHtml_attributes_list(MyParser.Html_attributes_listContext ctx);
	/**
	 * Visit a parse tree produced by {@link MyParser#interpolation}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitInterpolation(MyParser.InterpolationContext ctx);
	/**
	 * Visit a parse tree produced by {@link MyParser#reactive_parameter}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitReactive_parameter(MyParser.Reactive_parameterContext ctx);
	/**
	 * Visit a parse tree produced by {@link MyParser#parameter}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitParameter(MyParser.ParameterContext ctx);
	/**
	 * Visit a parse tree produced by {@link MyParser#pipe}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPipe(MyParser.PipeContext ctx);
	/**
	 * Visit a parse tree produced by {@link MyParser#pipe_names}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPipe_names(MyParser.Pipe_namesContext ctx);
	/**
	 * Visit a parse tree produced by {@link MyParser#attributes}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAttributes(MyParser.AttributesContext ctx);
	/**
	 * Visit a parse tree produced by {@link MyParser#dircetive}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDircetive(MyParser.DircetiveContext ctx);
	/**
	 * Visit a parse tree produced by {@link MyParser#ngfor}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNgfor(MyParser.NgforContext ctx);
	/**
	 * Visit a parse tree produced by {@link MyParser#ngif}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNgif(MyParser.NgifContext ctx);
	/**
	 * Visit a parse tree produced by {@link MyParser#event}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEvent(MyParser.EventContext ctx);
	/**
	 * Visit a parse tree produced by {@link MyParser#state_declaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitState_declaration(MyParser.State_declarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link MyParser#navigation_statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNavigation_statement(MyParser.Navigation_statementContext ctx);
	/**
	 * Visit a parse tree produced by {@link MyParser#state_mutation}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitState_mutation(MyParser.State_mutationContext ctx);
	/**
	 * Visit a parse tree produced by {@link MyParser#storeDecl}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStoreDecl(MyParser.StoreDeclContext ctx);
	/**
	 * Visit a parse tree produced by {@link MyParser#stateBlock}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStateBlock(MyParser.StateBlockContext ctx);
	/**
	 * Visit a parse tree produced by {@link MyParser#stateVar}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStateVar(MyParser.StateVarContext ctx);
	/**
	 * Visit a parse tree produced by {@link MyParser#actionsBlock}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitActionsBlock(MyParser.ActionsBlockContext ctx);
	/**
	 * Visit a parse tree produced by {@link MyParser#actionDecl}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitActionDecl(MyParser.ActionDeclContext ctx);
	/**
	 * Visit a parse tree produced by {@link MyParser#reducerBlock}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitReducerBlock(MyParser.ReducerBlockContext ctx);
	/**
	 * Visit a parse tree produced by {@link MyParser#reducerDecl}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitReducerDecl(MyParser.ReducerDeclContext ctx);
	/**
	 * Visit a parse tree produced by {@link MyParser#selectorsBlock}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSelectorsBlock(MyParser.SelectorsBlockContext ctx);
	/**
	 * Visit a parse tree produced by {@link MyParser#selectorDecl}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSelectorDecl(MyParser.SelectorDeclContext ctx);
}