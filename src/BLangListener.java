// Generated from ..\src\BLang.g4 by ANTLR 4.7.2
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link BLangParser}.
 */
public interface BLangListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link BLangParser#prog}.
	 * @param ctx the parse tree
	 */
	void enterProg(BLangParser.ProgContext ctx);
	/**
	 * Exit a parse tree produced by {@link BLangParser#prog}.
	 * @param ctx the parse tree
	 */
	void exitProg(BLangParser.ProgContext ctx);
	/**
	 * Enter a parse tree produced by {@link BLangParser#stmts}.
	 * @param ctx the parse tree
	 */
	void enterStmts(BLangParser.StmtsContext ctx);
	/**
	 * Exit a parse tree produced by {@link BLangParser#stmts}.
	 * @param ctx the parse tree
	 */
	void exitStmts(BLangParser.StmtsContext ctx);
	/**
	 * Enter a parse tree produced by {@link BLangParser#stmt}.
	 * @param ctx the parse tree
	 */
	void enterStmt(BLangParser.StmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link BLangParser#stmt}.
	 * @param ctx the parse tree
	 */
	void exitStmt(BLangParser.StmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link BLangParser#expr}.
	 * @param ctx the parse tree
	 */
	void enterExpr(BLangParser.ExprContext ctx);
	/**
	 * Exit a parse tree produced by {@link BLangParser#expr}.
	 * @param ctx the parse tree
	 */
	void exitExpr(BLangParser.ExprContext ctx);
	/**
	 * Enter a parse tree produced by {@link BLangParser#term}.
	 * @param ctx the parse tree
	 */
	void enterTerm(BLangParser.TermContext ctx);
	/**
	 * Exit a parse tree produced by {@link BLangParser#term}.
	 * @param ctx the parse tree
	 */
	void exitTerm(BLangParser.TermContext ctx);
	/**
	 * Enter a parse tree produced by {@link BLangParser#fac}.
	 * @param ctx the parse tree
	 */
	void enterFac(BLangParser.FacContext ctx);
	/**
	 * Exit a parse tree produced by {@link BLangParser#fac}.
	 * @param ctx the parse tree
	 */
	void exitFac(BLangParser.FacContext ctx);
	/**
	 * Enter a parse tree produced by {@link BLangParser#identity}.
	 * @param ctx the parse tree
	 */
	void enterIdentity(BLangParser.IdentityContext ctx);
	/**
	 * Exit a parse tree produced by {@link BLangParser#identity}.
	 * @param ctx the parse tree
	 */
	void exitIdentity(BLangParser.IdentityContext ctx);
	/**
	 * Enter a parse tree produced by {@link BLangParser#condition}.
	 * @param ctx the parse tree
	 */
	void enterCondition(BLangParser.ConditionContext ctx);
	/**
	 * Exit a parse tree produced by {@link BLangParser#condition}.
	 * @param ctx the parse tree
	 */
	void exitCondition(BLangParser.ConditionContext ctx);
	/**
	 * Enter a parse tree produced by {@link BLangParser#boolOp}.
	 * @param ctx the parse tree
	 */
	void enterBoolOp(BLangParser.BoolOpContext ctx);
	/**
	 * Exit a parse tree produced by {@link BLangParser#boolOp}.
	 * @param ctx the parse tree
	 */
	void exitBoolOp(BLangParser.BoolOpContext ctx);
}