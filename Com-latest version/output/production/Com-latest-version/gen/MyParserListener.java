// Generated from C:/Users/USER/Desktop/Com-latest-version/Com-latest version/output/production/Com-latest-version/MyParser.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link MyParser}.
 */
public interface MyParserListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link MyParser#project}.
	 * @param ctx the parse tree
	 */
	void enterProject(MyParser.ProjectContext ctx);
	/**
	 * Exit a parse tree produced by {@link MyParser#project}.
	 * @param ctx the parse tree
	 */
	void exitProject(MyParser.ProjectContext ctx);
	/**
	 * Enter a parse tree produced by {@link MyParser#imports}.
	 * @param ctx the parse tree
	 */
	void enterImports(MyParser.ImportsContext ctx);
	/**
	 * Exit a parse tree produced by {@link MyParser#imports}.
	 * @param ctx the parse tree
	 */
	void exitImports(MyParser.ImportsContext ctx);
	/**
	 * Enter a parse tree produced by {@link MyParser#class_declaration}.
	 * @param ctx the parse tree
	 */
	void enterClass_declaration(MyParser.Class_declarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link MyParser#class_declaration}.
	 * @param ctx the parse tree
	 */
	void exitClass_declaration(MyParser.Class_declarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link MyParser#structure_name}.
	 * @param ctx the parse tree
	 */
	void enterStructure_name(MyParser.Structure_nameContext ctx);
	/**
	 * Exit a parse tree produced by {@link MyParser#structure_name}.
	 * @param ctx the parse tree
	 */
	void exitStructure_name(MyParser.Structure_nameContext ctx);
	/**
	 * Enter a parse tree produced by {@link MyParser#parameters}.
	 * @param ctx the parse tree
	 */
	void enterParameters(MyParser.ParametersContext ctx);
	/**
	 * Exit a parse tree produced by {@link MyParser#parameters}.
	 * @param ctx the parse tree
	 */
	void exitParameters(MyParser.ParametersContext ctx);
	/**
	 * Enter a parse tree produced by {@link MyParser#data_type}.
	 * @param ctx the parse tree
	 */
	void enterData_type(MyParser.Data_typeContext ctx);
	/**
	 * Exit a parse tree produced by {@link MyParser#data_type}.
	 * @param ctx the parse tree
	 */
	void exitData_type(MyParser.Data_typeContext ctx);
	/**
	 * Enter a parse tree produced by {@link MyParser#array_declaration}.
	 * @param ctx the parse tree
	 */
	void enterArray_declaration(MyParser.Array_declarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link MyParser#array_declaration}.
	 * @param ctx the parse tree
	 */
	void exitArray_declaration(MyParser.Array_declarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link MyParser#array_name}.
	 * @param ctx the parse tree
	 */
	void enterArray_name(MyParser.Array_nameContext ctx);
	/**
	 * Exit a parse tree produced by {@link MyParser#array_name}.
	 * @param ctx the parse tree
	 */
	void exitArray_name(MyParser.Array_nameContext ctx);
	/**
	 * Enter a parse tree produced by {@link MyParser#array_elements}.
	 * @param ctx the parse tree
	 */
	void enterArray_elements(MyParser.Array_elementsContext ctx);
	/**
	 * Exit a parse tree produced by {@link MyParser#array_elements}.
	 * @param ctx the parse tree
	 */
	void exitArray_elements(MyParser.Array_elementsContext ctx);
	/**
	 * Enter a parse tree produced by {@link MyParser#function}.
	 * @param ctx the parse tree
	 */
	void enterFunction(MyParser.FunctionContext ctx);
	/**
	 * Exit a parse tree produced by {@link MyParser#function}.
	 * @param ctx the parse tree
	 */
	void exitFunction(MyParser.FunctionContext ctx);
	/**
	 * Enter a parse tree produced by {@link MyParser#function_call}.
	 * @param ctx the parse tree
	 */
	void enterFunction_call(MyParser.Function_callContext ctx);
	/**
	 * Exit a parse tree produced by {@link MyParser#function_call}.
	 * @param ctx the parse tree
	 */
	void exitFunction_call(MyParser.Function_callContext ctx);
	/**
	 * Enter a parse tree produced by {@link MyParser#function_name}.
	 * @param ctx the parse tree
	 */
	void enterFunction_name(MyParser.Function_nameContext ctx);
	/**
	 * Exit a parse tree produced by {@link MyParser#function_name}.
	 * @param ctx the parse tree
	 */
	void exitFunction_name(MyParser.Function_nameContext ctx);
	/**
	 * Enter a parse tree produced by {@link MyParser#fun_param}.
	 * @param ctx the parse tree
	 */
	void enterFun_param(MyParser.Fun_paramContext ctx);
	/**
	 * Exit a parse tree produced by {@link MyParser#fun_param}.
	 * @param ctx the parse tree
	 */
	void exitFun_param(MyParser.Fun_paramContext ctx);
	/**
	 * Enter a parse tree produced by {@link MyParser#function_body}.
	 * @param ctx the parse tree
	 */
	void enterFunction_body(MyParser.Function_bodyContext ctx);
	/**
	 * Exit a parse tree produced by {@link MyParser#function_body}.
	 * @param ctx the parse tree
	 */
	void exitFunction_body(MyParser.Function_bodyContext ctx);
	/**
	 * Enter a parse tree produced by {@link MyParser#let_declaration}.
	 * @param ctx the parse tree
	 */
	void enterLet_declaration(MyParser.Let_declarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link MyParser#let_declaration}.
	 * @param ctx the parse tree
	 */
	void exitLet_declaration(MyParser.Let_declarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link MyParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterStatement(MyParser.StatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link MyParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitStatement(MyParser.StatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link MyParser#variable_statement}.
	 * @param ctx the parse tree
	 */
	void enterVariable_statement(MyParser.Variable_statementContext ctx);
	/**
	 * Exit a parse tree produced by {@link MyParser#variable_statement}.
	 * @param ctx the parse tree
	 */
	void exitVariable_statement(MyParser.Variable_statementContext ctx);
	/**
	 * Enter a parse tree produced by {@link MyParser#assignment_statement}.
	 * @param ctx the parse tree
	 */
	void enterAssignment_statement(MyParser.Assignment_statementContext ctx);
	/**
	 * Exit a parse tree produced by {@link MyParser#assignment_statement}.
	 * @param ctx the parse tree
	 */
	void exitAssignment_statement(MyParser.Assignment_statementContext ctx);
	/**
	 * Enter a parse tree produced by {@link MyParser#variable}.
	 * @param ctx the parse tree
	 */
	void enterVariable(MyParser.VariableContext ctx);
	/**
	 * Exit a parse tree produced by {@link MyParser#variable}.
	 * @param ctx the parse tree
	 */
	void exitVariable(MyParser.VariableContext ctx);
	/**
	 * Enter a parse tree produced by {@link MyParser#value}.
	 * @param ctx the parse tree
	 */
	void enterValue(MyParser.ValueContext ctx);
	/**
	 * Exit a parse tree produced by {@link MyParser#value}.
	 * @param ctx the parse tree
	 */
	void exitValue(MyParser.ValueContext ctx);
	/**
	 * Enter a parse tree produced by {@link MyParser#method}.
	 * @param ctx the parse tree
	 */
	void enterMethod(MyParser.MethodContext ctx);
	/**
	 * Exit a parse tree produced by {@link MyParser#method}.
	 * @param ctx the parse tree
	 */
	void exitMethod(MyParser.MethodContext ctx);
	/**
	 * Enter a parse tree produced by {@link MyParser#array_literal}.
	 * @param ctx the parse tree
	 */
	void enterArray_literal(MyParser.Array_literalContext ctx);
	/**
	 * Exit a parse tree produced by {@link MyParser#array_literal}.
	 * @param ctx the parse tree
	 */
	void exitArray_literal(MyParser.Array_literalContext ctx);
	/**
	 * Enter a parse tree produced by {@link MyParser#object_literal}.
	 * @param ctx the parse tree
	 */
	void enterObject_literal(MyParser.Object_literalContext ctx);
	/**
	 * Exit a parse tree produced by {@link MyParser#object_literal}.
	 * @param ctx the parse tree
	 */
	void exitObject_literal(MyParser.Object_literalContext ctx);
	/**
	 * Enter a parse tree produced by {@link MyParser#array}.
	 * @param ctx the parse tree
	 */
	void enterArray(MyParser.ArrayContext ctx);
	/**
	 * Exit a parse tree produced by {@link MyParser#array}.
	 * @param ctx the parse tree
	 */
	void exitArray(MyParser.ArrayContext ctx);
	/**
	 * Enter a parse tree produced by {@link MyParser#args}.
	 * @param ctx the parse tree
	 */
	void enterArgs(MyParser.ArgsContext ctx);
	/**
	 * Exit a parse tree produced by {@link MyParser#args}.
	 * @param ctx the parse tree
	 */
	void exitArgs(MyParser.ArgsContext ctx);
	/**
	 * Enter a parse tree produced by {@link MyParser#condition_statement}.
	 * @param ctx the parse tree
	 */
	void enterCondition_statement(MyParser.Condition_statementContext ctx);
	/**
	 * Exit a parse tree produced by {@link MyParser#condition_statement}.
	 * @param ctx the parse tree
	 */
	void exitCondition_statement(MyParser.Condition_statementContext ctx);
	/**
	 * Enter a parse tree produced by {@link MyParser#expression_statement}.
	 * @param ctx the parse tree
	 */
	void enterExpression_statement(MyParser.Expression_statementContext ctx);
	/**
	 * Exit a parse tree produced by {@link MyParser#expression_statement}.
	 * @param ctx the parse tree
	 */
	void exitExpression_statement(MyParser.Expression_statementContext ctx);
	/**
	 * Enter a parse tree produced by {@link MyParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterExpression(MyParser.ExpressionContext ctx);
	/**
	 * Exit a parse tree produced by {@link MyParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitExpression(MyParser.ExpressionContext ctx);
	/**
	 * Enter a parse tree produced by {@link MyParser#expr}.
	 * @param ctx the parse tree
	 */
	void enterExpr(MyParser.ExprContext ctx);
	/**
	 * Exit a parse tree produced by {@link MyParser#expr}.
	 * @param ctx the parse tree
	 */
	void exitExpr(MyParser.ExprContext ctx);
	/**
	 * Enter a parse tree produced by {@link MyParser#arrowFunction}.
	 * @param ctx the parse tree
	 */
	void enterArrowFunction(MyParser.ArrowFunctionContext ctx);
	/**
	 * Exit a parse tree produced by {@link MyParser#arrowFunction}.
	 * @param ctx the parse tree
	 */
	void exitArrowFunction(MyParser.ArrowFunctionContext ctx);
	/**
	 * Enter a parse tree produced by {@link MyParser#arrowParamList}.
	 * @param ctx the parse tree
	 */
	void enterArrowParamList(MyParser.ArrowParamListContext ctx);
	/**
	 * Exit a parse tree produced by {@link MyParser#arrowParamList}.
	 * @param ctx the parse tree
	 */
	void exitArrowParamList(MyParser.ArrowParamListContext ctx);
	/**
	 * Enter a parse tree produced by {@link MyParser#arrowBody}.
	 * @param ctx the parse tree
	 */
	void enterArrowBody(MyParser.ArrowBodyContext ctx);
	/**
	 * Exit a parse tree produced by {@link MyParser#arrowBody}.
	 * @param ctx the parse tree
	 */
	void exitArrowBody(MyParser.ArrowBodyContext ctx);
	/**
	 * Enter a parse tree produced by {@link MyParser#arrow_param}.
	 * @param ctx the parse tree
	 */
	void enterArrow_param(MyParser.Arrow_paramContext ctx);
	/**
	 * Exit a parse tree produced by {@link MyParser#arrow_param}.
	 * @param ctx the parse tree
	 */
	void exitArrow_param(MyParser.Arrow_paramContext ctx);
	/**
	 * Enter a parse tree produced by {@link MyParser#leftOperations}.
	 * @param ctx the parse tree
	 */
	void enterLeftOperations(MyParser.LeftOperationsContext ctx);
	/**
	 * Exit a parse tree produced by {@link MyParser#leftOperations}.
	 * @param ctx the parse tree
	 */
	void exitLeftOperations(MyParser.LeftOperationsContext ctx);
	/**
	 * Enter a parse tree produced by {@link MyParser#rightOperations}.
	 * @param ctx the parse tree
	 */
	void enterRightOperations(MyParser.RightOperationsContext ctx);
	/**
	 * Exit a parse tree produced by {@link MyParser#rightOperations}.
	 * @param ctx the parse tree
	 */
	void exitRightOperations(MyParser.RightOperationsContext ctx);
	/**
	 * Enter a parse tree produced by {@link MyParser#fullOperation}.
	 * @param ctx the parse tree
	 */
	void enterFullOperation(MyParser.FullOperationContext ctx);
	/**
	 * Exit a parse tree produced by {@link MyParser#fullOperation}.
	 * @param ctx the parse tree
	 */
	void exitFullOperation(MyParser.FullOperationContext ctx);
	/**
	 * Enter a parse tree produced by {@link MyParser#operators}.
	 * @param ctx the parse tree
	 */
	void enterOperators(MyParser.OperatorsContext ctx);
	/**
	 * Exit a parse tree produced by {@link MyParser#operators}.
	 * @param ctx the parse tree
	 */
	void exitOperators(MyParser.OperatorsContext ctx);
	/**
	 * Enter a parse tree produced by {@link MyParser#comparator}.
	 * @param ctx the parse tree
	 */
	void enterComparator(MyParser.ComparatorContext ctx);
	/**
	 * Exit a parse tree produced by {@link MyParser#comparator}.
	 * @param ctx the parse tree
	 */
	void exitComparator(MyParser.ComparatorContext ctx);
	/**
	 * Enter a parse tree produced by {@link MyParser#if}.
	 * @param ctx the parse tree
	 */
	void enterIf(MyParser.IfContext ctx);
	/**
	 * Exit a parse tree produced by {@link MyParser#if}.
	 * @param ctx the parse tree
	 */
	void exitIf(MyParser.IfContext ctx);
	/**
	 * Enter a parse tree produced by {@link MyParser#else}.
	 * @param ctx the parse tree
	 */
	void enterElse(MyParser.ElseContext ctx);
	/**
	 * Exit a parse tree produced by {@link MyParser#else}.
	 * @param ctx the parse tree
	 */
	void exitElse(MyParser.ElseContext ctx);
	/**
	 * Enter a parse tree produced by {@link MyParser#return_statement}.
	 * @param ctx the parse tree
	 */
	void enterReturn_statement(MyParser.Return_statementContext ctx);
	/**
	 * Exit a parse tree produced by {@link MyParser#return_statement}.
	 * @param ctx the parse tree
	 */
	void exitReturn_statement(MyParser.Return_statementContext ctx);
	/**
	 * Enter a parse tree produced by {@link MyParser#component}.
	 * @param ctx the parse tree
	 */
	void enterComponent(MyParser.ComponentContext ctx);
	/**
	 * Exit a parse tree produced by {@link MyParser#component}.
	 * @param ctx the parse tree
	 */
	void exitComponent(MyParser.ComponentContext ctx);
	/**
	 * Enter a parse tree produced by {@link MyParser#comp_attributes}.
	 * @param ctx the parse tree
	 */
	void enterComp_attributes(MyParser.Comp_attributesContext ctx);
	/**
	 * Exit a parse tree produced by {@link MyParser#comp_attributes}.
	 * @param ctx the parse tree
	 */
	void exitComp_attributes(MyParser.Comp_attributesContext ctx);
	/**
	 * Enter a parse tree produced by {@link MyParser#selector}.
	 * @param ctx the parse tree
	 */
	void enterSelector(MyParser.SelectorContext ctx);
	/**
	 * Exit a parse tree produced by {@link MyParser#selector}.
	 * @param ctx the parse tree
	 */
	void exitSelector(MyParser.SelectorContext ctx);
	/**
	 * Enter a parse tree produced by {@link MyParser#template}.
	 * @param ctx the parse tree
	 */
	void enterTemplate(MyParser.TemplateContext ctx);
	/**
	 * Exit a parse tree produced by {@link MyParser#template}.
	 * @param ctx the parse tree
	 */
	void exitTemplate(MyParser.TemplateContext ctx);
	/**
	 * Enter a parse tree produced by {@link MyParser#html}.
	 * @param ctx the parse tree
	 */
	void enterHtml(MyParser.HtmlContext ctx);
	/**
	 * Exit a parse tree produced by {@link MyParser#html}.
	 * @param ctx the parse tree
	 */
	void exitHtml(MyParser.HtmlContext ctx);
	/**
	 * Enter a parse tree produced by {@link MyParser#elements}.
	 * @param ctx the parse tree
	 */
	void enterElements(MyParser.ElementsContext ctx);
	/**
	 * Exit a parse tree produced by {@link MyParser#elements}.
	 * @param ctx the parse tree
	 */
	void exitElements(MyParser.ElementsContext ctx);
	/**
	 * Enter a parse tree produced by {@link MyParser#htmlElement}.
	 * @param ctx the parse tree
	 */
	void enterHtmlElement(MyParser.HtmlElementContext ctx);
	/**
	 * Exit a parse tree produced by {@link MyParser#htmlElement}.
	 * @param ctx the parse tree
	 */
	void exitHtmlElement(MyParser.HtmlElementContext ctx);
	/**
	 * Enter a parse tree produced by {@link MyParser#htmlChardata}.
	 * @param ctx the parse tree
	 */
	void enterHtmlChardata(MyParser.HtmlChardataContext ctx);
	/**
	 * Exit a parse tree produced by {@link MyParser#htmlChardata}.
	 * @param ctx the parse tree
	 */
	void exitHtmlChardata(MyParser.HtmlChardataContext ctx);
	/**
	 * Enter a parse tree produced by {@link MyParser#html_attributes}.
	 * @param ctx the parse tree
	 */
	void enterHtml_attributes(MyParser.Html_attributesContext ctx);
	/**
	 * Exit a parse tree produced by {@link MyParser#html_attributes}.
	 * @param ctx the parse tree
	 */
	void exitHtml_attributes(MyParser.Html_attributesContext ctx);
	/**
	 * Enter a parse tree produced by {@link MyParser#html_attributes_list}.
	 * @param ctx the parse tree
	 */
	void enterHtml_attributes_list(MyParser.Html_attributes_listContext ctx);
	/**
	 * Exit a parse tree produced by {@link MyParser#html_attributes_list}.
	 * @param ctx the parse tree
	 */
	void exitHtml_attributes_list(MyParser.Html_attributes_listContext ctx);
	/**
	 * Enter a parse tree produced by {@link MyParser#interpolation}.
	 * @param ctx the parse tree
	 */
	void enterInterpolation(MyParser.InterpolationContext ctx);
	/**
	 * Exit a parse tree produced by {@link MyParser#interpolation}.
	 * @param ctx the parse tree
	 */
	void exitInterpolation(MyParser.InterpolationContext ctx);
	/**
	 * Enter a parse tree produced by {@link MyParser#reactive_parameter}.
	 * @param ctx the parse tree
	 */
	void enterReactive_parameter(MyParser.Reactive_parameterContext ctx);
	/**
	 * Exit a parse tree produced by {@link MyParser#reactive_parameter}.
	 * @param ctx the parse tree
	 */
	void exitReactive_parameter(MyParser.Reactive_parameterContext ctx);
	/**
	 * Enter a parse tree produced by {@link MyParser#parameter}.
	 * @param ctx the parse tree
	 */
	void enterParameter(MyParser.ParameterContext ctx);
	/**
	 * Exit a parse tree produced by {@link MyParser#parameter}.
	 * @param ctx the parse tree
	 */
	void exitParameter(MyParser.ParameterContext ctx);
	/**
	 * Enter a parse tree produced by {@link MyParser#pipe}.
	 * @param ctx the parse tree
	 */
	void enterPipe(MyParser.PipeContext ctx);
	/**
	 * Exit a parse tree produced by {@link MyParser#pipe}.
	 * @param ctx the parse tree
	 */
	void exitPipe(MyParser.PipeContext ctx);
	/**
	 * Enter a parse tree produced by {@link MyParser#pipe_names}.
	 * @param ctx the parse tree
	 */
	void enterPipe_names(MyParser.Pipe_namesContext ctx);
	/**
	 * Exit a parse tree produced by {@link MyParser#pipe_names}.
	 * @param ctx the parse tree
	 */
	void exitPipe_names(MyParser.Pipe_namesContext ctx);
	/**
	 * Enter a parse tree produced by {@link MyParser#attributes}.
	 * @param ctx the parse tree
	 */
	void enterAttributes(MyParser.AttributesContext ctx);
	/**
	 * Exit a parse tree produced by {@link MyParser#attributes}.
	 * @param ctx the parse tree
	 */
	void exitAttributes(MyParser.AttributesContext ctx);
	/**
	 * Enter a parse tree produced by {@link MyParser#dircetive}.
	 * @param ctx the parse tree
	 */
	void enterDircetive(MyParser.DircetiveContext ctx);
	/**
	 * Exit a parse tree produced by {@link MyParser#dircetive}.
	 * @param ctx the parse tree
	 */
	void exitDircetive(MyParser.DircetiveContext ctx);
	/**
	 * Enter a parse tree produced by {@link MyParser#ngfor}.
	 * @param ctx the parse tree
	 */
	void enterNgfor(MyParser.NgforContext ctx);
	/**
	 * Exit a parse tree produced by {@link MyParser#ngfor}.
	 * @param ctx the parse tree
	 */
	void exitNgfor(MyParser.NgforContext ctx);
	/**
	 * Enter a parse tree produced by {@link MyParser#ngif}.
	 * @param ctx the parse tree
	 */
	void enterNgif(MyParser.NgifContext ctx);
	/**
	 * Exit a parse tree produced by {@link MyParser#ngif}.
	 * @param ctx the parse tree
	 */
	void exitNgif(MyParser.NgifContext ctx);
	/**
	 * Enter a parse tree produced by {@link MyParser#event}.
	 * @param ctx the parse tree
	 */
	void enterEvent(MyParser.EventContext ctx);
	/**
	 * Exit a parse tree produced by {@link MyParser#event}.
	 * @param ctx the parse tree
	 */
	void exitEvent(MyParser.EventContext ctx);
	/**
	 * Enter a parse tree produced by {@link MyParser#state_declaration}.
	 * @param ctx the parse tree
	 */
	void enterState_declaration(MyParser.State_declarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link MyParser#state_declaration}.
	 * @param ctx the parse tree
	 */
	void exitState_declaration(MyParser.State_declarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link MyParser#navigation_statement}.
	 * @param ctx the parse tree
	 */
	void enterNavigation_statement(MyParser.Navigation_statementContext ctx);
	/**
	 * Exit a parse tree produced by {@link MyParser#navigation_statement}.
	 * @param ctx the parse tree
	 */
	void exitNavigation_statement(MyParser.Navigation_statementContext ctx);
	/**
	 * Enter a parse tree produced by {@link MyParser#state_mutation}.
	 * @param ctx the parse tree
	 */
	void enterState_mutation(MyParser.State_mutationContext ctx);
	/**
	 * Exit a parse tree produced by {@link MyParser#state_mutation}.
	 * @param ctx the parse tree
	 */
	void exitState_mutation(MyParser.State_mutationContext ctx);
	/**
	 * Enter a parse tree produced by {@link MyParser#storeDecl}.
	 * @param ctx the parse tree
	 */
	void enterStoreDecl(MyParser.StoreDeclContext ctx);
	/**
	 * Exit a parse tree produced by {@link MyParser#storeDecl}.
	 * @param ctx the parse tree
	 */
	void exitStoreDecl(MyParser.StoreDeclContext ctx);
	/**
	 * Enter a parse tree produced by {@link MyParser#stateBlock}.
	 * @param ctx the parse tree
	 */
	void enterStateBlock(MyParser.StateBlockContext ctx);
	/**
	 * Exit a parse tree produced by {@link MyParser#stateBlock}.
	 * @param ctx the parse tree
	 */
	void exitStateBlock(MyParser.StateBlockContext ctx);
	/**
	 * Enter a parse tree produced by {@link MyParser#stateVar}.
	 * @param ctx the parse tree
	 */
	void enterStateVar(MyParser.StateVarContext ctx);
	/**
	 * Exit a parse tree produced by {@link MyParser#stateVar}.
	 * @param ctx the parse tree
	 */
	void exitStateVar(MyParser.StateVarContext ctx);
	/**
	 * Enter a parse tree produced by {@link MyParser#actionsBlock}.
	 * @param ctx the parse tree
	 */
	void enterActionsBlock(MyParser.ActionsBlockContext ctx);
	/**
	 * Exit a parse tree produced by {@link MyParser#actionsBlock}.
	 * @param ctx the parse tree
	 */
	void exitActionsBlock(MyParser.ActionsBlockContext ctx);
	/**
	 * Enter a parse tree produced by {@link MyParser#actionDecl}.
	 * @param ctx the parse tree
	 */
	void enterActionDecl(MyParser.ActionDeclContext ctx);
	/**
	 * Exit a parse tree produced by {@link MyParser#actionDecl}.
	 * @param ctx the parse tree
	 */
	void exitActionDecl(MyParser.ActionDeclContext ctx);
	/**
	 * Enter a parse tree produced by {@link MyParser#reducerBlock}.
	 * @param ctx the parse tree
	 */
	void enterReducerBlock(MyParser.ReducerBlockContext ctx);
	/**
	 * Exit a parse tree produced by {@link MyParser#reducerBlock}.
	 * @param ctx the parse tree
	 */
	void exitReducerBlock(MyParser.ReducerBlockContext ctx);
	/**
	 * Enter a parse tree produced by {@link MyParser#reducerDecl}.
	 * @param ctx the parse tree
	 */
	void enterReducerDecl(MyParser.ReducerDeclContext ctx);
	/**
	 * Exit a parse tree produced by {@link MyParser#reducerDecl}.
	 * @param ctx the parse tree
	 */
	void exitReducerDecl(MyParser.ReducerDeclContext ctx);
	/**
	 * Enter a parse tree produced by {@link MyParser#selectorsBlock}.
	 * @param ctx the parse tree
	 */
	void enterSelectorsBlock(MyParser.SelectorsBlockContext ctx);
	/**
	 * Exit a parse tree produced by {@link MyParser#selectorsBlock}.
	 * @param ctx the parse tree
	 */
	void exitSelectorsBlock(MyParser.SelectorsBlockContext ctx);
	/**
	 * Enter a parse tree produced by {@link MyParser#selectorDecl}.
	 * @param ctx the parse tree
	 */
	void enterSelectorDecl(MyParser.SelectorDeclContext ctx);
	/**
	 * Exit a parse tree produced by {@link MyParser#selectorDecl}.
	 * @param ctx the parse tree
	 */
	void exitSelectorDecl(MyParser.SelectorDeclContext ctx);
}