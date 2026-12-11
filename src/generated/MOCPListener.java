// Generated from antlr/MOCP.g4 by ANTLR 4.13.0

package generated;

import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link MOCPParser}.
 */
public interface MOCPListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link MOCPParser#programa}.
	 * @param ctx the parse tree
	 */
	void enterPrograma(MOCPParser.ProgramaContext ctx);
	/**
	 * Exit a parse tree produced by {@link MOCPParser#programa}.
	 * @param ctx the parse tree
	 */
	void exitPrograma(MOCPParser.ProgramaContext ctx);
	/**
	 * Enter a parse tree produced by {@link MOCPParser#prototipo}.
	 * @param ctx the parse tree
	 */
	void enterPrototipo(MOCPParser.PrototipoContext ctx);
	/**
	 * Exit a parse tree produced by {@link MOCPParser#prototipo}.
	 * @param ctx the parse tree
	 */
	void exitPrototipo(MOCPParser.PrototipoContext ctx);
	/**
	 * Enter a parse tree produced by {@link MOCPParser#funcao}.
	 * @param ctx the parse tree
	 */
	void enterFuncao(MOCPParser.FuncaoContext ctx);
	/**
	 * Exit a parse tree produced by {@link MOCPParser#funcao}.
	 * @param ctx the parse tree
	 */
	void exitFuncao(MOCPParser.FuncaoContext ctx);
	/**
	 * Enter a parse tree produced by {@link MOCPParser#retornoNome}.
	 * @param ctx the parse tree
	 */
	void enterRetornoNome(MOCPParser.RetornoNomeContext ctx);
	/**
	 * Exit a parse tree produced by {@link MOCPParser#retornoNome}.
	 * @param ctx the parse tree
	 */
	void exitRetornoNome(MOCPParser.RetornoNomeContext ctx);
	/**
	 * Enter a parse tree produced by {@link MOCPParser#declaracaoGlobal}.
	 * @param ctx the parse tree
	 */
	void enterDeclaracaoGlobal(MOCPParser.DeclaracaoGlobalContext ctx);
	/**
	 * Exit a parse tree produced by {@link MOCPParser#declaracaoGlobal}.
	 * @param ctx the parse tree
	 */
	void exitDeclaracaoGlobal(MOCPParser.DeclaracaoGlobalContext ctx);
	/**
	 * Enter a parse tree produced by {@link MOCPParser#bloco}.
	 * @param ctx the parse tree
	 */
	void enterBloco(MOCPParser.BlocoContext ctx);
	/**
	 * Exit a parse tree produced by {@link MOCPParser#bloco}.
	 * @param ctx the parse tree
	 */
	void exitBloco(MOCPParser.BlocoContext ctx);
	/**
	 * Enter a parse tree produced by {@link MOCPParser#instrucao}.
	 * @param ctx the parse tree
	 */
	void enterInstrucao(MOCPParser.InstrucaoContext ctx);
	/**
	 * Exit a parse tree produced by {@link MOCPParser#instrucao}.
	 * @param ctx the parse tree
	 */
	void exitInstrucao(MOCPParser.InstrucaoContext ctx);
	/**
	 * Enter a parse tree produced by {@link MOCPParser#seInstrucao}.
	 * @param ctx the parse tree
	 */
	void enterSeInstrucao(MOCPParser.SeInstrucaoContext ctx);
	/**
	 * Exit a parse tree produced by {@link MOCPParser#seInstrucao}.
	 * @param ctx the parse tree
	 */
	void exitSeInstrucao(MOCPParser.SeInstrucaoContext ctx);
	/**
	 * Enter a parse tree produced by {@link MOCPParser#enquantoInstrucao}.
	 * @param ctx the parse tree
	 */
	void enterEnquantoInstrucao(MOCPParser.EnquantoInstrucaoContext ctx);
	/**
	 * Exit a parse tree produced by {@link MOCPParser#enquantoInstrucao}.
	 * @param ctx the parse tree
	 */
	void exitEnquantoInstrucao(MOCPParser.EnquantoInstrucaoContext ctx);
	/**
	 * Enter a parse tree produced by {@link MOCPParser#paraInstrucao}.
	 * @param ctx the parse tree
	 */
	void enterParaInstrucao(MOCPParser.ParaInstrucaoContext ctx);
	/**
	 * Exit a parse tree produced by {@link MOCPParser#paraInstrucao}.
	 * @param ctx the parse tree
	 */
	void exitParaInstrucao(MOCPParser.ParaInstrucaoContext ctx);
	/**
	 * Enter a parse tree produced by {@link MOCPParser#paraInit}.
	 * @param ctx the parse tree
	 */
	void enterParaInit(MOCPParser.ParaInitContext ctx);
	/**
	 * Exit a parse tree produced by {@link MOCPParser#paraInit}.
	 * @param ctx the parse tree
	 */
	void exitParaInit(MOCPParser.ParaInitContext ctx);
	/**
	 * Enter a parse tree produced by {@link MOCPParser#paraUpdate}.
	 * @param ctx the parse tree
	 */
	void enterParaUpdate(MOCPParser.ParaUpdateContext ctx);
	/**
	 * Exit a parse tree produced by {@link MOCPParser#paraUpdate}.
	 * @param ctx the parse tree
	 */
	void exitParaUpdate(MOCPParser.ParaUpdateContext ctx);
	/**
	 * Enter a parse tree produced by {@link MOCPParser#retorno}.
	 * @param ctx the parse tree
	 */
	void enterRetorno(MOCPParser.RetornoContext ctx);
	/**
	 * Exit a parse tree produced by {@link MOCPParser#retorno}.
	 * @param ctx the parse tree
	 */
	void exitRetorno(MOCPParser.RetornoContext ctx);
	/**
	 * Enter a parse tree produced by {@link MOCPParser#declaracaoVar}.
	 * @param ctx the parse tree
	 */
	void enterDeclaracaoVar(MOCPParser.DeclaracaoVarContext ctx);
	/**
	 * Exit a parse tree produced by {@link MOCPParser#declaracaoVar}.
	 * @param ctx the parse tree
	 */
	void exitDeclaracaoVar(MOCPParser.DeclaracaoVarContext ctx);
	/**
	 * Enter a parse tree produced by {@link MOCPParser#declarador}.
	 * @param ctx the parse tree
	 */
	void enterDeclarador(MOCPParser.DeclaradorContext ctx);
	/**
	 * Exit a parse tree produced by {@link MOCPParser#declarador}.
	 * @param ctx the parse tree
	 */
	void exitDeclarador(MOCPParser.DeclaradorContext ctx);
	/**
	 * Enter a parse tree produced by {@link MOCPParser#dimensoes}.
	 * @param ctx the parse tree
	 */
	void enterDimensoes(MOCPParser.DimensoesContext ctx);
	/**
	 * Exit a parse tree produced by {@link MOCPParser#dimensoes}.
	 * @param ctx the parse tree
	 */
	void exitDimensoes(MOCPParser.DimensoesContext ctx);
	/**
	 * Enter a parse tree produced by {@link MOCPParser#inicializador}.
	 * @param ctx the parse tree
	 */
	void enterInicializador(MOCPParser.InicializadorContext ctx);
	/**
	 * Exit a parse tree produced by {@link MOCPParser#inicializador}.
	 * @param ctx the parse tree
	 */
	void exitInicializador(MOCPParser.InicializadorContext ctx);
	/**
	 * Enter a parse tree produced by {@link MOCPParser#listaInicializadores}.
	 * @param ctx the parse tree
	 */
	void enterListaInicializadores(MOCPParser.ListaInicializadoresContext ctx);
	/**
	 * Exit a parse tree produced by {@link MOCPParser#listaInicializadores}.
	 * @param ctx the parse tree
	 */
	void exitListaInicializadores(MOCPParser.ListaInicializadoresContext ctx);
	/**
	 * Enter a parse tree produced by {@link MOCPParser#parametrosDecl}.
	 * @param ctx the parse tree
	 */
	void enterParametrosDecl(MOCPParser.ParametrosDeclContext ctx);
	/**
	 * Exit a parse tree produced by {@link MOCPParser#parametrosDecl}.
	 * @param ctx the parse tree
	 */
	void exitParametrosDecl(MOCPParser.ParametrosDeclContext ctx);
	/**
	 * Enter a parse tree produced by {@link MOCPParser#parametro}.
	 * @param ctx the parse tree
	 */
	void enterParametro(MOCPParser.ParametroContext ctx);
	/**
	 * Exit a parse tree produced by {@link MOCPParser#parametro}.
	 * @param ctx the parse tree
	 */
	void exitParametro(MOCPParser.ParametroContext ctx);
	/**
	 * Enter a parse tree produced by {@link MOCPParser#atribuicao}.
	 * @param ctx the parse tree
	 */
	void enterAtribuicao(MOCPParser.AtribuicaoContext ctx);
	/**
	 * Exit a parse tree produced by {@link MOCPParser#atribuicao}.
	 * @param ctx the parse tree
	 */
	void exitAtribuicao(MOCPParser.AtribuicaoContext ctx);
	/**
	 * Enter a parse tree produced by {@link MOCPParser#acesso}.
	 * @param ctx the parse tree
	 */
	void enterAcesso(MOCPParser.AcessoContext ctx);
	/**
	 * Exit a parse tree produced by {@link MOCPParser#acesso}.
	 * @param ctx the parse tree
	 */
	void exitAcesso(MOCPParser.AcessoContext ctx);
	/**
	 * Enter a parse tree produced by {@link MOCPParser#indice}.
	 * @param ctx the parse tree
	 */
	void enterIndice(MOCPParser.IndiceContext ctx);
	/**
	 * Exit a parse tree produced by {@link MOCPParser#indice}.
	 * @param ctx the parse tree
	 */
	void exitIndice(MOCPParser.IndiceContext ctx);
	/**
	 * Enter a parse tree produced by {@link MOCPParser#chamadaFuncao}.
	 * @param ctx the parse tree
	 */
	void enterChamadaFuncao(MOCPParser.ChamadaFuncaoContext ctx);
	/**
	 * Exit a parse tree produced by {@link MOCPParser#chamadaFuncao}.
	 * @param ctx the parse tree
	 */
	void exitChamadaFuncao(MOCPParser.ChamadaFuncaoContext ctx);
	/**
	 * Enter a parse tree produced by {@link MOCPParser#nomeFuncao}.
	 * @param ctx the parse tree
	 */
	void enterNomeFuncao(MOCPParser.NomeFuncaoContext ctx);
	/**
	 * Exit a parse tree produced by {@link MOCPParser#nomeFuncao}.
	 * @param ctx the parse tree
	 */
	void exitNomeFuncao(MOCPParser.NomeFuncaoContext ctx);
	/**
	 * Enter a parse tree produced by {@link MOCPParser#argumentos}.
	 * @param ctx the parse tree
	 */
	void enterArgumentos(MOCPParser.ArgumentosContext ctx);
	/**
	 * Exit a parse tree produced by {@link MOCPParser#argumentos}.
	 * @param ctx the parse tree
	 */
	void exitArgumentos(MOCPParser.ArgumentosContext ctx);
	/**
	 * Enter a parse tree produced by {@link MOCPParser#condicao}.
	 * @param ctx the parse tree
	 */
	void enterCondicao(MOCPParser.CondicaoContext ctx);
	/**
	 * Exit a parse tree produced by {@link MOCPParser#condicao}.
	 * @param ctx the parse tree
	 */
	void exitCondicao(MOCPParser.CondicaoContext ctx);
	/**
	 * Enter a parse tree produced by {@link MOCPParser#expr}.
	 * @param ctx the parse tree
	 */
	void enterExpr(MOCPParser.ExprContext ctx);
	/**
	 * Exit a parse tree produced by {@link MOCPParser#expr}.
	 * @param ctx the parse tree
	 */
	void exitExpr(MOCPParser.ExprContext ctx);
	/**
	 * Enter a parse tree produced by {@link MOCPParser#orExpr}.
	 * @param ctx the parse tree
	 */
	void enterOrExpr(MOCPParser.OrExprContext ctx);
	/**
	 * Exit a parse tree produced by {@link MOCPParser#orExpr}.
	 * @param ctx the parse tree
	 */
	void exitOrExpr(MOCPParser.OrExprContext ctx);
	/**
	 * Enter a parse tree produced by {@link MOCPParser#andExpr}.
	 * @param ctx the parse tree
	 */
	void enterAndExpr(MOCPParser.AndExprContext ctx);
	/**
	 * Exit a parse tree produced by {@link MOCPParser#andExpr}.
	 * @param ctx the parse tree
	 */
	void exitAndExpr(MOCPParser.AndExprContext ctx);
	/**
	 * Enter a parse tree produced by {@link MOCPParser#equalityExpr}.
	 * @param ctx the parse tree
	 */
	void enterEqualityExpr(MOCPParser.EqualityExprContext ctx);
	/**
	 * Exit a parse tree produced by {@link MOCPParser#equalityExpr}.
	 * @param ctx the parse tree
	 */
	void exitEqualityExpr(MOCPParser.EqualityExprContext ctx);
	/**
	 * Enter a parse tree produced by {@link MOCPParser#relationalExpr}.
	 * @param ctx the parse tree
	 */
	void enterRelationalExpr(MOCPParser.RelationalExprContext ctx);
	/**
	 * Exit a parse tree produced by {@link MOCPParser#relationalExpr}.
	 * @param ctx the parse tree
	 */
	void exitRelationalExpr(MOCPParser.RelationalExprContext ctx);
	/**
	 * Enter a parse tree produced by {@link MOCPParser#additiveExpr}.
	 * @param ctx the parse tree
	 */
	void enterAdditiveExpr(MOCPParser.AdditiveExprContext ctx);
	/**
	 * Exit a parse tree produced by {@link MOCPParser#additiveExpr}.
	 * @param ctx the parse tree
	 */
	void exitAdditiveExpr(MOCPParser.AdditiveExprContext ctx);
	/**
	 * Enter a parse tree produced by {@link MOCPParser#multiplicativeExpr}.
	 * @param ctx the parse tree
	 */
	void enterMultiplicativeExpr(MOCPParser.MultiplicativeExprContext ctx);
	/**
	 * Exit a parse tree produced by {@link MOCPParser#multiplicativeExpr}.
	 * @param ctx the parse tree
	 */
	void exitMultiplicativeExpr(MOCPParser.MultiplicativeExprContext ctx);
	/**
	 * Enter a parse tree produced by {@link MOCPParser#unaryExpr}.
	 * @param ctx the parse tree
	 */
	void enterUnaryExpr(MOCPParser.UnaryExprContext ctx);
	/**
	 * Exit a parse tree produced by {@link MOCPParser#unaryExpr}.
	 * @param ctx the parse tree
	 */
	void exitUnaryExpr(MOCPParser.UnaryExprContext ctx);
	/**
	 * Enter a parse tree produced by {@link MOCPParser#castExpr}.
	 * @param ctx the parse tree
	 */
	void enterCastExpr(MOCPParser.CastExprContext ctx);
	/**
	 * Exit a parse tree produced by {@link MOCPParser#castExpr}.
	 * @param ctx the parse tree
	 */
	void exitCastExpr(MOCPParser.CastExprContext ctx);
	/**
	 * Enter a parse tree produced by {@link MOCPParser#primaryExpr}.
	 * @param ctx the parse tree
	 */
	void enterPrimaryExpr(MOCPParser.PrimaryExprContext ctx);
	/**
	 * Exit a parse tree produced by {@link MOCPParser#primaryExpr}.
	 * @param ctx the parse tree
	 */
	void exitPrimaryExpr(MOCPParser.PrimaryExprContext ctx);
	/**
	 * Enter a parse tree produced by {@link MOCPParser#literal}.
	 * @param ctx the parse tree
	 */
	void enterLiteral(MOCPParser.LiteralContext ctx);
	/**
	 * Exit a parse tree produced by {@link MOCPParser#literal}.
	 * @param ctx the parse tree
	 */
	void exitLiteral(MOCPParser.LiteralContext ctx);
	/**
	 * Enter a parse tree produced by {@link MOCPParser#tipo}.
	 * @param ctx the parse tree
	 */
	void enterTipo(MOCPParser.TipoContext ctx);
	/**
	 * Exit a parse tree produced by {@link MOCPParser#tipo}.
	 * @param ctx the parse tree
	 */
	void exitTipo(MOCPParser.TipoContext ctx);
	/**
	 * Enter a parse tree produced by {@link MOCPParser#tipoBase}.
	 * @param ctx the parse tree
	 */
	void enterTipoBase(MOCPParser.TipoBaseContext ctx);
	/**
	 * Exit a parse tree produced by {@link MOCPParser#tipoBase}.
	 * @param ctx the parse tree
	 */
	void exitTipoBase(MOCPParser.TipoBaseContext ctx);
}