// Generated from antlr/MOCP.g4 by ANTLR 4.13.0

package generated;

import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link MOCPParser}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface MOCPVisitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link MOCPParser#programa}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPrograma(MOCPParser.ProgramaContext ctx);
	/**
	 * Visit a parse tree produced by {@link MOCPParser#prototipo}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPrototipo(MOCPParser.PrototipoContext ctx);
	/**
	 * Visit a parse tree produced by {@link MOCPParser#funcao}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFuncao(MOCPParser.FuncaoContext ctx);
	/**
	 * Visit a parse tree produced by {@link MOCPParser#retornoNome}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitRetornoNome(MOCPParser.RetornoNomeContext ctx);
	/**
	 * Visit a parse tree produced by {@link MOCPParser#declaracaoGlobal}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDeclaracaoGlobal(MOCPParser.DeclaracaoGlobalContext ctx);
	/**
	 * Visit a parse tree produced by {@link MOCPParser#bloco}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBloco(MOCPParser.BlocoContext ctx);
	/**
	 * Visit a parse tree produced by {@link MOCPParser#instrucao}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitInstrucao(MOCPParser.InstrucaoContext ctx);
	/**
	 * Visit a parse tree produced by {@link MOCPParser#seInstrucao}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSeInstrucao(MOCPParser.SeInstrucaoContext ctx);
	/**
	 * Visit a parse tree produced by {@link MOCPParser#enquantoInstrucao}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEnquantoInstrucao(MOCPParser.EnquantoInstrucaoContext ctx);
	/**
	 * Visit a parse tree produced by {@link MOCPParser#paraInstrucao}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitParaInstrucao(MOCPParser.ParaInstrucaoContext ctx);
	/**
	 * Visit a parse tree produced by {@link MOCPParser#paraInit}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitParaInit(MOCPParser.ParaInitContext ctx);
	/**
	 * Visit a parse tree produced by {@link MOCPParser#paraUpdate}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitParaUpdate(MOCPParser.ParaUpdateContext ctx);
	/**
	 * Visit a parse tree produced by {@link MOCPParser#retorno}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitRetorno(MOCPParser.RetornoContext ctx);
	/**
	 * Visit a parse tree produced by {@link MOCPParser#declaracaoVar}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDeclaracaoVar(MOCPParser.DeclaracaoVarContext ctx);
	/**
	 * Visit a parse tree produced by {@link MOCPParser#declarador}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDeclarador(MOCPParser.DeclaradorContext ctx);
	/**
	 * Visit a parse tree produced by {@link MOCPParser#dimensoes}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDimensoes(MOCPParser.DimensoesContext ctx);
	/**
	 * Visit a parse tree produced by {@link MOCPParser#inicializador}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitInicializador(MOCPParser.InicializadorContext ctx);
	/**
	 * Visit a parse tree produced by {@link MOCPParser#listaInicializadores}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitListaInicializadores(MOCPParser.ListaInicializadoresContext ctx);
	/**
	 * Visit a parse tree produced by {@link MOCPParser#parametrosDecl}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitParametrosDecl(MOCPParser.ParametrosDeclContext ctx);
	/**
	 * Visit a parse tree produced by {@link MOCPParser#parametro}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitParametro(MOCPParser.ParametroContext ctx);
	/**
	 * Visit a parse tree produced by {@link MOCPParser#atribuicao}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAtribuicao(MOCPParser.AtribuicaoContext ctx);
	/**
	 * Visit a parse tree produced by {@link MOCPParser#acesso}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAcesso(MOCPParser.AcessoContext ctx);
	/**
	 * Visit a parse tree produced by {@link MOCPParser#indice}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIndice(MOCPParser.IndiceContext ctx);
	/**
	 * Visit a parse tree produced by {@link MOCPParser#chamadaFuncao}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitChamadaFuncao(MOCPParser.ChamadaFuncaoContext ctx);
	/**
	 * Visit a parse tree produced by {@link MOCPParser#nomeFuncao}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNomeFuncao(MOCPParser.NomeFuncaoContext ctx);
	/**
	 * Visit a parse tree produced by {@link MOCPParser#argumentos}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArgumentos(MOCPParser.ArgumentosContext ctx);
	/**
	 * Visit a parse tree produced by {@link MOCPParser#condicao}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCondicao(MOCPParser.CondicaoContext ctx);
	/**
	 * Visit a parse tree produced by {@link MOCPParser#expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpr(MOCPParser.ExprContext ctx);
	/**
	 * Visit a parse tree produced by {@link MOCPParser#orExpr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitOrExpr(MOCPParser.OrExprContext ctx);
	/**
	 * Visit a parse tree produced by {@link MOCPParser#andExpr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAndExpr(MOCPParser.AndExprContext ctx);
	/**
	 * Visit a parse tree produced by {@link MOCPParser#equalityExpr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEqualityExpr(MOCPParser.EqualityExprContext ctx);
	/**
	 * Visit a parse tree produced by {@link MOCPParser#relationalExpr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitRelationalExpr(MOCPParser.RelationalExprContext ctx);
	/**
	 * Visit a parse tree produced by {@link MOCPParser#additiveExpr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAdditiveExpr(MOCPParser.AdditiveExprContext ctx);
	/**
	 * Visit a parse tree produced by {@link MOCPParser#multiplicativeExpr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMultiplicativeExpr(MOCPParser.MultiplicativeExprContext ctx);
	/**
	 * Visit a parse tree produced by {@link MOCPParser#unaryExpr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitUnaryExpr(MOCPParser.UnaryExprContext ctx);
	/**
	 * Visit a parse tree produced by {@link MOCPParser#castExpr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCastExpr(MOCPParser.CastExprContext ctx);
	/**
	 * Visit a parse tree produced by {@link MOCPParser#primaryExpr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPrimaryExpr(MOCPParser.PrimaryExprContext ctx);
	/**
	 * Visit a parse tree produced by {@link MOCPParser#literal}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLiteral(MOCPParser.LiteralContext ctx);
	/**
	 * Visit a parse tree produced by {@link MOCPParser#tipo}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTipo(MOCPParser.TipoContext ctx);
	/**
	 * Visit a parse tree produced by {@link MOCPParser#tipoBase}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTipoBase(MOCPParser.TipoBaseContext ctx);
}