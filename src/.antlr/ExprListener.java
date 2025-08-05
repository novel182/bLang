// Generated from c:/Users/Novel/OneDrive/Desktop/Project/src/Expr.g4 by ANTLR 4.13.1
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link ExprParser}.
 */
public interface ExprListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link ExprParser#prog}.
	 * @param ctx the parse tree
	 */
	void enterProg(ExprParser.ProgContext ctx);
	/**
	 * Exit a parse tree produced by {@link ExprParser#prog}.
	 * @param ctx the parse tree
	 */
	void exitProg(ExprParser.ProgContext ctx);
	/**
	 * Enter a parse tree produced by {@link ExprParser#stmts}.
	 * @param ctx the parse tree
	 */
	void enterStmts(ExprParser.StmtsContext ctx);
	/**
	 * Exit a parse tree produced by {@link ExprParser#stmts}.
	 * @param ctx the parse tree
	 */
	void exitStmts(ExprParser.StmtsContext ctx);
	/**
	 * Enter a parse tree produced by {@link ExprParser#stmt}.
	 * @param ctx the parse tree
	 */
	void enterStmt(ExprParser.StmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link ExprParser#stmt}.
	 * @param ctx the parse tree
	 */
	void exitStmt(ExprParser.StmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link ExprParser#expr}.
	 * @param ctx the parse tree
	 */
	void enterExpr(ExprParser.ExprContext ctx);
	/**
	 * Exit a parse tree produced by {@link ExprParser#expr}.
	 * @param ctx the parse tree
	 */
	void exitExpr(ExprParser.ExprContext ctx);
	/**
	 * Enter a parse tree produced by {@link ExprParser#term}.
	 * @param ctx the parse tree
	 */
	void enterTerm(ExprParser.TermContext ctx);
	/**
	 * Exit a parse tree produced by {@link ExprParser#term}.
	 * @param ctx the parse tree
	 */
	void exitTerm(ExprParser.TermContext ctx);
	/**
	 * Enter a parse tree produced by {@link ExprParser#fac}.
	 * @param ctx the parse tree
	 */
	void enterFac(ExprParser.FacContext ctx);
	/**
	 * Exit a parse tree produced by {@link ExprParser#fac}.
	 * @param ctx the parse tree
	 */
	void exitFac(ExprParser.FacContext ctx);
	/**
	 * Enter a parse tree produced by {@link ExprParser#identity}.
	 * @param ctx the parse tree
	 */
	void enterIdentity(ExprParser.IdentityContext ctx);
	/**
	 * Exit a parse tree produced by {@link ExprParser#identity}.
	 * @param ctx the parse tree
	 */
	void exitIdentity(ExprParser.IdentityContext ctx);
	/**
	 * Enter a parse tree produced by {@link ExprParser#condition}.
	 * @param ctx the parse tree
	 */
	void enterCondition(ExprParser.ConditionContext ctx);
	/**
	 * Exit a parse tree produced by {@link ExprParser#condition}.
	 * @param ctx the parse tree
	 */
	void exitCondition(ExprParser.ConditionContext ctx);
	/**
	 * Enter a parse tree produced by {@link ExprParser#boolOp}.
	 * @param ctx the parse tree
	 */
	void enterBoolOp(ExprParser.BoolOpContext ctx);
	/**
	 * Exit a parse tree produced by {@link ExprParser#boolOp}.
	 * @param ctx the parse tree
	 */
	void exitBoolOp(ExprParser.BoolOpContext ctx);
}