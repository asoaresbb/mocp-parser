// Generated from antlr/MOCP.g4 by ANTLR 4.13.0

package generated;

import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.tree.*;
import java.util.List;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue"})
public class MOCPParser extends Parser {
	static { RuntimeMetaData.checkVersion("4.13.0", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		INTEIRO=1, REAL=2, VAZIO=3, PRINCIPAL=4, SE=5, SENAO=6, ENQUANTO=7, PARA=8, 
		RETORNAR=9, LER=10, LERC=11, LERS=12, ESCREVER=13, ESCREVERC=14, ESCREVERV=15, 
		ESCREVERS=16, OR=17, AND=18, NOT=19, EQ=20, NEQ=21, LE=22, GE=23, LT=24, 
		GT=25, ASSIGN=26, PLUS=27, MINUS=28, MULT=29, DIV=30, MOD=31, LPAREN=32, 
		RPAREN=33, LBRACE=34, RBRACE=35, LBRACK=36, RBRACK=37, SEMI=38, COMMA=39, 
		INT_LITERAL=40, REAL_LITERAL=41, STRING_LITERAL=42, CHAR_LITERAL=43, ID=44, 
		KW_INT=45, KW_DOUBLE=46, KW_VOID=47, KW_MAIN=48, KW_IF=49, KW_ELSE=50, 
		KW_WHILE=51, KW_FOR=52, KW_RETURN=53, KW_READ=54, KW_READC=55, KW_READS=56, 
		KW_WRITE=57, KW_WRITEC=58, KW_WRITEV=59, KW_WRITES=60, LINE_COMMENT=61, 
		BLOCK_COMMENT=62, WS=63;
	public static final int
		RULE_programa = 0, RULE_prototipo = 1, RULE_funcao = 2, RULE_retornoNome = 3, 
		RULE_declaracaoGlobal = 4, RULE_bloco = 5, RULE_instrucao = 6, RULE_seInstrucao = 7, 
		RULE_enquantoInstrucao = 8, RULE_paraInstrucao = 9, RULE_paraInit = 10, 
		RULE_paraUpdate = 11, RULE_retorno = 12, RULE_declaracaoVar = 13, RULE_declarador = 14, 
		RULE_dimensoes = 15, RULE_inicializador = 16, RULE_listaInicializadores = 17, 
		RULE_parametrosDecl = 18, RULE_parametro = 19, RULE_atribuicao = 20, RULE_acesso = 21, 
		RULE_indice = 22, RULE_chamadaFuncao = 23, RULE_nomeFuncao = 24, RULE_argumentos = 25, 
		RULE_condicao = 26, RULE_expr = 27, RULE_orExpr = 28, RULE_andExpr = 29, 
		RULE_equalityExpr = 30, RULE_relationalExpr = 31, RULE_additiveExpr = 32, 
		RULE_multiplicativeExpr = 33, RULE_unaryExpr = 34, RULE_castExpr = 35, 
		RULE_primaryExpr = 36, RULE_literal = 37, RULE_tipo = 38, RULE_tipoBase = 39;
	private static String[] makeRuleNames() {
		return new String[] {
			"programa", "prototipo", "funcao", "retornoNome", "declaracaoGlobal", 
			"bloco", "instrucao", "seInstrucao", "enquantoInstrucao", "paraInstrucao", 
			"paraInit", "paraUpdate", "retorno", "declaracaoVar", "declarador", "dimensoes", 
			"inicializador", "listaInicializadores", "parametrosDecl", "parametro", 
			"atribuicao", "acesso", "indice", "chamadaFuncao", "nomeFuncao", "argumentos", 
			"condicao", "expr", "orExpr", "andExpr", "equalityExpr", "relationalExpr", 
			"additiveExpr", "multiplicativeExpr", "unaryExpr", "castExpr", "primaryExpr", 
			"literal", "tipo", "tipoBase"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, "'inteiro'", "'real'", "'vazio'", "'principal'", "'se'", "'senao'", 
			"'enquanto'", "'para'", "'retornar'", "'ler'", "'lerc'", "'lers'", "'escrever'", 
			"'escreverc'", "'escreverv'", "'escrevers'", "'||'", "'&&'", "'!'", "'=='", 
			"'!='", "'<='", "'>='", "'<'", "'>'", "'='", "'+'", "'-'", "'*'", "'/'", 
			"'%'", "'('", "')'", "'{'", "'}'", "'['", "']'", "';'", "','", null, 
			null, null, null, null, "'int'", "'double'", "'void'", "'main'", "'if'", 
			"'else'", "'while'", "'for'", "'return'", "'read'", "'readc'", "'reads'", 
			"'write'", "'writec'", "'writev'", "'writes'"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, "INTEIRO", "REAL", "VAZIO", "PRINCIPAL", "SE", "SENAO", "ENQUANTO", 
			"PARA", "RETORNAR", "LER", "LERC", "LERS", "ESCREVER", "ESCREVERC", "ESCREVERV", 
			"ESCREVERS", "OR", "AND", "NOT", "EQ", "NEQ", "LE", "GE", "LT", "GT", 
			"ASSIGN", "PLUS", "MINUS", "MULT", "DIV", "MOD", "LPAREN", "RPAREN", 
			"LBRACE", "RBRACE", "LBRACK", "RBRACK", "SEMI", "COMMA", "INT_LITERAL", 
			"REAL_LITERAL", "STRING_LITERAL", "CHAR_LITERAL", "ID", "KW_INT", "KW_DOUBLE", 
			"KW_VOID", "KW_MAIN", "KW_IF", "KW_ELSE", "KW_WHILE", "KW_FOR", "KW_RETURN", 
			"KW_READ", "KW_READC", "KW_READS", "KW_WRITE", "KW_WRITEC", "KW_WRITEV", 
			"KW_WRITES", "LINE_COMMENT", "BLOCK_COMMENT", "WS"
		};
	}
	private static final String[] _SYMBOLIC_NAMES = makeSymbolicNames();
	public static final Vocabulary VOCABULARY = new VocabularyImpl(_LITERAL_NAMES, _SYMBOLIC_NAMES);

	/**
	 * @deprecated Use {@link #VOCABULARY} instead.
	 */
	@Deprecated
	public static final String[] tokenNames;
	static {
		tokenNames = new String[_SYMBOLIC_NAMES.length];
		for (int i = 0; i < tokenNames.length; i++) {
			tokenNames[i] = VOCABULARY.getLiteralName(i);
			if (tokenNames[i] == null) {
				tokenNames[i] = VOCABULARY.getSymbolicName(i);
			}

			if (tokenNames[i] == null) {
				tokenNames[i] = "<INVALID>";
			}
		}
	}

	@Override
	@Deprecated
	public String[] getTokenNames() {
		return tokenNames;
	}

	@Override

	public Vocabulary getVocabulary() {
		return VOCABULARY;
	}

	@Override
	public String getGrammarFileName() { return "MOCP.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public ATN getATN() { return _ATN; }

	public MOCPParser(TokenStream input) {
		super(input);
		_interp = new ParserATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ProgramaContext extends ParserRuleContext {
		public TerminalNode EOF() { return getToken(MOCPParser.EOF, 0); }
		public List<PrototipoContext> prototipo() {
			return getRuleContexts(PrototipoContext.class);
		}
		public PrototipoContext prototipo(int i) {
			return getRuleContext(PrototipoContext.class,i);
		}
		public List<DeclaracaoGlobalContext> declaracaoGlobal() {
			return getRuleContexts(DeclaracaoGlobalContext.class);
		}
		public DeclaracaoGlobalContext declaracaoGlobal(int i) {
			return getRuleContext(DeclaracaoGlobalContext.class,i);
		}
		public List<FuncaoContext> funcao() {
			return getRuleContexts(FuncaoContext.class);
		}
		public FuncaoContext funcao(int i) {
			return getRuleContext(FuncaoContext.class,i);
		}
		public ProgramaContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_programa; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MOCPListener ) ((MOCPListener)listener).enterPrograma(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MOCPListener ) ((MOCPListener)listener).exitPrograma(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MOCPVisitor ) return ((MOCPVisitor<? extends T>)visitor).visitPrograma(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ProgramaContext programa() throws RecognitionException {
		ProgramaContext _localctx = new ProgramaContext(_ctx, getState());
		enterRule(_localctx, 0, RULE_programa);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(83);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,0,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(80);
					prototipo();
					}
					} 
				}
				setState(85);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,0,_ctx);
			}
			setState(89);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,1,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(86);
					declaracaoGlobal();
					}
					} 
				}
				setState(91);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,1,_ctx);
			}
			setState(93); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(92);
				funcao();
				}
				}
				setState(95); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( (((_la) & ~0x3f) == 0 && ((1L << _la) & 14L) != 0) );
			setState(97);
			match(EOF);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class PrototipoContext extends ParserRuleContext {
		public TipoContext tipo() {
			return getRuleContext(TipoContext.class,0);
		}
		public RetornoNomeContext retornoNome() {
			return getRuleContext(RetornoNomeContext.class,0);
		}
		public TerminalNode LPAREN() { return getToken(MOCPParser.LPAREN, 0); }
		public ParametrosDeclContext parametrosDecl() {
			return getRuleContext(ParametrosDeclContext.class,0);
		}
		public TerminalNode RPAREN() { return getToken(MOCPParser.RPAREN, 0); }
		public TerminalNode SEMI() { return getToken(MOCPParser.SEMI, 0); }
		public PrototipoContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_prototipo; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MOCPListener ) ((MOCPListener)listener).enterPrototipo(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MOCPListener ) ((MOCPListener)listener).exitPrototipo(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MOCPVisitor ) return ((MOCPVisitor<? extends T>)visitor).visitPrototipo(this);
			else return visitor.visitChildren(this);
		}
	}

	public final PrototipoContext prototipo() throws RecognitionException {
		PrototipoContext _localctx = new PrototipoContext(_ctx, getState());
		enterRule(_localctx, 2, RULE_prototipo);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(99);
			tipo();
			setState(100);
			retornoNome();
			setState(101);
			match(LPAREN);
			setState(102);
			parametrosDecl();
			setState(103);
			match(RPAREN);
			setState(104);
			match(SEMI);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class FuncaoContext extends ParserRuleContext {
		public TipoContext tipo() {
			return getRuleContext(TipoContext.class,0);
		}
		public RetornoNomeContext retornoNome() {
			return getRuleContext(RetornoNomeContext.class,0);
		}
		public TerminalNode LPAREN() { return getToken(MOCPParser.LPAREN, 0); }
		public ParametrosDeclContext parametrosDecl() {
			return getRuleContext(ParametrosDeclContext.class,0);
		}
		public TerminalNode RPAREN() { return getToken(MOCPParser.RPAREN, 0); }
		public BlocoContext bloco() {
			return getRuleContext(BlocoContext.class,0);
		}
		public FuncaoContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_funcao; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MOCPListener ) ((MOCPListener)listener).enterFuncao(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MOCPListener ) ((MOCPListener)listener).exitFuncao(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MOCPVisitor ) return ((MOCPVisitor<? extends T>)visitor).visitFuncao(this);
			else return visitor.visitChildren(this);
		}
	}

	public final FuncaoContext funcao() throws RecognitionException {
		FuncaoContext _localctx = new FuncaoContext(_ctx, getState());
		enterRule(_localctx, 4, RULE_funcao);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(106);
			tipo();
			setState(107);
			retornoNome();
			setState(108);
			match(LPAREN);
			setState(109);
			parametrosDecl();
			setState(110);
			match(RPAREN);
			setState(111);
			bloco();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class RetornoNomeContext extends ParserRuleContext {
		public TerminalNode PRINCIPAL() { return getToken(MOCPParser.PRINCIPAL, 0); }
		public TerminalNode ID() { return getToken(MOCPParser.ID, 0); }
		public RetornoNomeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_retornoNome; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MOCPListener ) ((MOCPListener)listener).enterRetornoNome(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MOCPListener ) ((MOCPListener)listener).exitRetornoNome(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MOCPVisitor ) return ((MOCPVisitor<? extends T>)visitor).visitRetornoNome(this);
			else return visitor.visitChildren(this);
		}
	}

	public final RetornoNomeContext retornoNome() throws RecognitionException {
		RetornoNomeContext _localctx = new RetornoNomeContext(_ctx, getState());
		enterRule(_localctx, 6, RULE_retornoNome);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(113);
			_la = _input.LA(1);
			if ( !(_la==PRINCIPAL || _la==ID) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class DeclaracaoGlobalContext extends ParserRuleContext {
		public DeclaracaoVarContext declaracaoVar() {
			return getRuleContext(DeclaracaoVarContext.class,0);
		}
		public TerminalNode SEMI() { return getToken(MOCPParser.SEMI, 0); }
		public DeclaracaoGlobalContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_declaracaoGlobal; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MOCPListener ) ((MOCPListener)listener).enterDeclaracaoGlobal(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MOCPListener ) ((MOCPListener)listener).exitDeclaracaoGlobal(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MOCPVisitor ) return ((MOCPVisitor<? extends T>)visitor).visitDeclaracaoGlobal(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DeclaracaoGlobalContext declaracaoGlobal() throws RecognitionException {
		DeclaracaoGlobalContext _localctx = new DeclaracaoGlobalContext(_ctx, getState());
		enterRule(_localctx, 8, RULE_declaracaoGlobal);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(115);
			declaracaoVar();
			setState(116);
			match(SEMI);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class BlocoContext extends ParserRuleContext {
		public TerminalNode LBRACE() { return getToken(MOCPParser.LBRACE, 0); }
		public TerminalNode RBRACE() { return getToken(MOCPParser.RBRACE, 0); }
		public List<InstrucaoContext> instrucao() {
			return getRuleContexts(InstrucaoContext.class);
		}
		public InstrucaoContext instrucao(int i) {
			return getRuleContext(InstrucaoContext.class,i);
		}
		public BlocoContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_bloco; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MOCPListener ) ((MOCPListener)listener).enterBloco(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MOCPListener ) ((MOCPListener)listener).exitBloco(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MOCPVisitor ) return ((MOCPVisitor<? extends T>)visitor).visitBloco(this);
			else return visitor.visitChildren(this);
		}
	}

	public final BlocoContext bloco() throws RecognitionException {
		BlocoContext _localctx = new BlocoContext(_ctx, getState());
		enterRule(_localctx, 10, RULE_bloco);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(118);
			match(LBRACE);
			setState(122);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 17884243951534L) != 0)) {
				{
				{
				setState(119);
				instrucao();
				}
				}
				setState(124);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(125);
			match(RBRACE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class InstrucaoContext extends ParserRuleContext {
		public DeclaracaoVarContext declaracaoVar() {
			return getRuleContext(DeclaracaoVarContext.class,0);
		}
		public TerminalNode SEMI() { return getToken(MOCPParser.SEMI, 0); }
		public AtribuicaoContext atribuicao() {
			return getRuleContext(AtribuicaoContext.class,0);
		}
		public ChamadaFuncaoContext chamadaFuncao() {
			return getRuleContext(ChamadaFuncaoContext.class,0);
		}
		public RetornoContext retorno() {
			return getRuleContext(RetornoContext.class,0);
		}
		public SeInstrucaoContext seInstrucao() {
			return getRuleContext(SeInstrucaoContext.class,0);
		}
		public EnquantoInstrucaoContext enquantoInstrucao() {
			return getRuleContext(EnquantoInstrucaoContext.class,0);
		}
		public ParaInstrucaoContext paraInstrucao() {
			return getRuleContext(ParaInstrucaoContext.class,0);
		}
		public BlocoContext bloco() {
			return getRuleContext(BlocoContext.class,0);
		}
		public InstrucaoContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_instrucao; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MOCPListener ) ((MOCPListener)listener).enterInstrucao(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MOCPListener ) ((MOCPListener)listener).exitInstrucao(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MOCPVisitor ) return ((MOCPVisitor<? extends T>)visitor).visitInstrucao(this);
			else return visitor.visitChildren(this);
		}
	}

	public final InstrucaoContext instrucao() throws RecognitionException {
		InstrucaoContext _localctx = new InstrucaoContext(_ctx, getState());
		enterRule(_localctx, 12, RULE_instrucao);
		try {
			setState(144);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,4,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(127);
				declaracaoVar();
				setState(128);
				match(SEMI);
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(130);
				atribuicao();
				setState(131);
				match(SEMI);
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(133);
				chamadaFuncao();
				setState(134);
				match(SEMI);
				}
				break;
			case 4:
				enterOuterAlt(_localctx, 4);
				{
				setState(136);
				retorno();
				setState(137);
				match(SEMI);
				}
				break;
			case 5:
				enterOuterAlt(_localctx, 5);
				{
				setState(139);
				seInstrucao();
				}
				break;
			case 6:
				enterOuterAlt(_localctx, 6);
				{
				setState(140);
				enquantoInstrucao();
				}
				break;
			case 7:
				enterOuterAlt(_localctx, 7);
				{
				setState(141);
				paraInstrucao();
				}
				break;
			case 8:
				enterOuterAlt(_localctx, 8);
				{
				setState(142);
				bloco();
				}
				break;
			case 9:
				enterOuterAlt(_localctx, 9);
				{
				setState(143);
				match(SEMI);
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class SeInstrucaoContext extends ParserRuleContext {
		public TerminalNode SE() { return getToken(MOCPParser.SE, 0); }
		public TerminalNode LPAREN() { return getToken(MOCPParser.LPAREN, 0); }
		public CondicaoContext condicao() {
			return getRuleContext(CondicaoContext.class,0);
		}
		public TerminalNode RPAREN() { return getToken(MOCPParser.RPAREN, 0); }
		public List<BlocoContext> bloco() {
			return getRuleContexts(BlocoContext.class);
		}
		public BlocoContext bloco(int i) {
			return getRuleContext(BlocoContext.class,i);
		}
		public TerminalNode SENAO() { return getToken(MOCPParser.SENAO, 0); }
		public SeInstrucaoContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_seInstrucao; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MOCPListener ) ((MOCPListener)listener).enterSeInstrucao(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MOCPListener ) ((MOCPListener)listener).exitSeInstrucao(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MOCPVisitor ) return ((MOCPVisitor<? extends T>)visitor).visitSeInstrucao(this);
			else return visitor.visitChildren(this);
		}
	}

	public final SeInstrucaoContext seInstrucao() throws RecognitionException {
		SeInstrucaoContext _localctx = new SeInstrucaoContext(_ctx, getState());
		enterRule(_localctx, 14, RULE_seInstrucao);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(146);
			match(SE);
			setState(147);
			match(LPAREN);
			setState(148);
			condicao();
			setState(149);
			match(RPAREN);
			setState(150);
			bloco();
			setState(153);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==SENAO) {
				{
				setState(151);
				match(SENAO);
				setState(152);
				bloco();
				}
			}

			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class EnquantoInstrucaoContext extends ParserRuleContext {
		public TerminalNode ENQUANTO() { return getToken(MOCPParser.ENQUANTO, 0); }
		public TerminalNode LPAREN() { return getToken(MOCPParser.LPAREN, 0); }
		public CondicaoContext condicao() {
			return getRuleContext(CondicaoContext.class,0);
		}
		public TerminalNode RPAREN() { return getToken(MOCPParser.RPAREN, 0); }
		public BlocoContext bloco() {
			return getRuleContext(BlocoContext.class,0);
		}
		public EnquantoInstrucaoContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_enquantoInstrucao; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MOCPListener ) ((MOCPListener)listener).enterEnquantoInstrucao(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MOCPListener ) ((MOCPListener)listener).exitEnquantoInstrucao(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MOCPVisitor ) return ((MOCPVisitor<? extends T>)visitor).visitEnquantoInstrucao(this);
			else return visitor.visitChildren(this);
		}
	}

	public final EnquantoInstrucaoContext enquantoInstrucao() throws RecognitionException {
		EnquantoInstrucaoContext _localctx = new EnquantoInstrucaoContext(_ctx, getState());
		enterRule(_localctx, 16, RULE_enquantoInstrucao);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(155);
			match(ENQUANTO);
			setState(156);
			match(LPAREN);
			setState(157);
			condicao();
			setState(158);
			match(RPAREN);
			setState(159);
			bloco();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ParaInstrucaoContext extends ParserRuleContext {
		public TerminalNode PARA() { return getToken(MOCPParser.PARA, 0); }
		public TerminalNode LPAREN() { return getToken(MOCPParser.LPAREN, 0); }
		public List<TerminalNode> SEMI() { return getTokens(MOCPParser.SEMI); }
		public TerminalNode SEMI(int i) {
			return getToken(MOCPParser.SEMI, i);
		}
		public TerminalNode RPAREN() { return getToken(MOCPParser.RPAREN, 0); }
		public BlocoContext bloco() {
			return getRuleContext(BlocoContext.class,0);
		}
		public ParaInitContext paraInit() {
			return getRuleContext(ParaInitContext.class,0);
		}
		public CondicaoContext condicao() {
			return getRuleContext(CondicaoContext.class,0);
		}
		public ParaUpdateContext paraUpdate() {
			return getRuleContext(ParaUpdateContext.class,0);
		}
		public ParaInstrucaoContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_paraInstrucao; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MOCPListener ) ((MOCPListener)listener).enterParaInstrucao(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MOCPListener ) ((MOCPListener)listener).exitParaInstrucao(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MOCPVisitor ) return ((MOCPVisitor<? extends T>)visitor).visitParaInstrucao(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ParaInstrucaoContext paraInstrucao() throws RecognitionException {
		ParaInstrucaoContext _localctx = new ParaInstrucaoContext(_ctx, getState());
		enterRule(_localctx, 18, RULE_paraInstrucao);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(161);
			match(PARA);
			setState(162);
			match(LPAREN);
			setState(164);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 17592186044430L) != 0)) {
				{
				setState(163);
				paraInit();
				}
			}

			setState(166);
			match(SEMI);
			setState(168);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 34089424518144L) != 0)) {
				{
				setState(167);
				condicao();
				}
			}

			setState(170);
			match(SEMI);
			setState(172);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==ID) {
				{
				setState(171);
				paraUpdate();
				}
			}

			setState(174);
			match(RPAREN);
			setState(175);
			bloco();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ParaInitContext extends ParserRuleContext {
		public AtribuicaoContext atribuicao() {
			return getRuleContext(AtribuicaoContext.class,0);
		}
		public DeclaracaoVarContext declaracaoVar() {
			return getRuleContext(DeclaracaoVarContext.class,0);
		}
		public ParaInitContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_paraInit; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MOCPListener ) ((MOCPListener)listener).enterParaInit(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MOCPListener ) ((MOCPListener)listener).exitParaInit(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MOCPVisitor ) return ((MOCPVisitor<? extends T>)visitor).visitParaInit(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ParaInitContext paraInit() throws RecognitionException {
		ParaInitContext _localctx = new ParaInitContext(_ctx, getState());
		enterRule(_localctx, 20, RULE_paraInit);
		try {
			setState(179);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case ID:
				enterOuterAlt(_localctx, 1);
				{
				setState(177);
				atribuicao();
				}
				break;
			case INTEIRO:
			case REAL:
			case VAZIO:
				enterOuterAlt(_localctx, 2);
				{
				setState(178);
				declaracaoVar();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ParaUpdateContext extends ParserRuleContext {
		public AtribuicaoContext atribuicao() {
			return getRuleContext(AtribuicaoContext.class,0);
		}
		public ParaUpdateContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_paraUpdate; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MOCPListener ) ((MOCPListener)listener).enterParaUpdate(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MOCPListener ) ((MOCPListener)listener).exitParaUpdate(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MOCPVisitor ) return ((MOCPVisitor<? extends T>)visitor).visitParaUpdate(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ParaUpdateContext paraUpdate() throws RecognitionException {
		ParaUpdateContext _localctx = new ParaUpdateContext(_ctx, getState());
		enterRule(_localctx, 22, RULE_paraUpdate);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(181);
			atribuicao();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class RetornoContext extends ParserRuleContext {
		public TerminalNode RETORNAR() { return getToken(MOCPParser.RETORNAR, 0); }
		public ExprContext expr() {
			return getRuleContext(ExprContext.class,0);
		}
		public RetornoContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_retorno; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MOCPListener ) ((MOCPListener)listener).enterRetorno(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MOCPListener ) ((MOCPListener)listener).exitRetorno(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MOCPVisitor ) return ((MOCPVisitor<? extends T>)visitor).visitRetorno(this);
			else return visitor.visitChildren(this);
		}
	}

	public final RetornoContext retorno() throws RecognitionException {
		RetornoContext _localctx = new RetornoContext(_ctx, getState());
		enterRule(_localctx, 24, RULE_retorno);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(183);
			match(RETORNAR);
			setState(185);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 34089424518144L) != 0)) {
				{
				setState(184);
				expr();
				}
			}

			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class DeclaracaoVarContext extends ParserRuleContext {
		public TipoContext tipo() {
			return getRuleContext(TipoContext.class,0);
		}
		public List<DeclaradorContext> declarador() {
			return getRuleContexts(DeclaradorContext.class);
		}
		public DeclaradorContext declarador(int i) {
			return getRuleContext(DeclaradorContext.class,i);
		}
		public List<TerminalNode> COMMA() { return getTokens(MOCPParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(MOCPParser.COMMA, i);
		}
		public DeclaracaoVarContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_declaracaoVar; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MOCPListener ) ((MOCPListener)listener).enterDeclaracaoVar(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MOCPListener ) ((MOCPListener)listener).exitDeclaracaoVar(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MOCPVisitor ) return ((MOCPVisitor<? extends T>)visitor).visitDeclaracaoVar(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DeclaracaoVarContext declaracaoVar() throws RecognitionException {
		DeclaracaoVarContext _localctx = new DeclaracaoVarContext(_ctx, getState());
		enterRule(_localctx, 26, RULE_declaracaoVar);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(187);
			tipo();
			setState(188);
			declarador();
			setState(193);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==COMMA) {
				{
				{
				setState(189);
				match(COMMA);
				setState(190);
				declarador();
				}
				}
				setState(195);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class DeclaradorContext extends ParserRuleContext {
		public TerminalNode ID() { return getToken(MOCPParser.ID, 0); }
		public DimensoesContext dimensoes() {
			return getRuleContext(DimensoesContext.class,0);
		}
		public TerminalNode ASSIGN() { return getToken(MOCPParser.ASSIGN, 0); }
		public InicializadorContext inicializador() {
			return getRuleContext(InicializadorContext.class,0);
		}
		public DeclaradorContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_declarador; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MOCPListener ) ((MOCPListener)listener).enterDeclarador(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MOCPListener ) ((MOCPListener)listener).exitDeclarador(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MOCPVisitor ) return ((MOCPVisitor<? extends T>)visitor).visitDeclarador(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DeclaradorContext declarador() throws RecognitionException {
		DeclaradorContext _localctx = new DeclaradorContext(_ctx, getState());
		enterRule(_localctx, 28, RULE_declarador);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(196);
			match(ID);
			setState(198);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==LBRACK) {
				{
				setState(197);
				dimensoes();
				}
			}

			setState(202);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==ASSIGN) {
				{
				setState(200);
				match(ASSIGN);
				setState(201);
				inicializador();
				}
			}

			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class DimensoesContext extends ParserRuleContext {
		public TerminalNode LBRACK() { return getToken(MOCPParser.LBRACK, 0); }
		public TerminalNode RBRACK() { return getToken(MOCPParser.RBRACK, 0); }
		public ExprContext expr() {
			return getRuleContext(ExprContext.class,0);
		}
		public DimensoesContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_dimensoes; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MOCPListener ) ((MOCPListener)listener).enterDimensoes(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MOCPListener ) ((MOCPListener)listener).exitDimensoes(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MOCPVisitor ) return ((MOCPVisitor<? extends T>)visitor).visitDimensoes(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DimensoesContext dimensoes() throws RecognitionException {
		DimensoesContext _localctx = new DimensoesContext(_ctx, getState());
		enterRule(_localctx, 30, RULE_dimensoes);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(204);
			match(LBRACK);
			setState(206);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 34089424518144L) != 0)) {
				{
				setState(205);
				expr();
				}
			}

			setState(208);
			match(RBRACK);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class InicializadorContext extends ParserRuleContext {
		public ExprContext expr() {
			return getRuleContext(ExprContext.class,0);
		}
		public TerminalNode LBRACE() { return getToken(MOCPParser.LBRACE, 0); }
		public TerminalNode RBRACE() { return getToken(MOCPParser.RBRACE, 0); }
		public ListaInicializadoresContext listaInicializadores() {
			return getRuleContext(ListaInicializadoresContext.class,0);
		}
		public InicializadorContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_inicializador; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MOCPListener ) ((MOCPListener)listener).enterInicializador(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MOCPListener ) ((MOCPListener)listener).exitInicializador(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MOCPVisitor ) return ((MOCPVisitor<? extends T>)visitor).visitInicializador(this);
			else return visitor.visitChildren(this);
		}
	}

	public final InicializadorContext inicializador() throws RecognitionException {
		InicializadorContext _localctx = new InicializadorContext(_ctx, getState());
		enterRule(_localctx, 32, RULE_inicializador);
		int _la;
		try {
			setState(216);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case LER:
			case LERC:
			case LERS:
			case ESCREVER:
			case ESCREVERC:
			case ESCREVERV:
			case ESCREVERS:
			case NOT:
			case MINUS:
			case LPAREN:
			case INT_LITERAL:
			case REAL_LITERAL:
			case STRING_LITERAL:
			case CHAR_LITERAL:
			case ID:
				enterOuterAlt(_localctx, 1);
				{
				setState(210);
				expr();
				}
				break;
			case LBRACE:
				enterOuterAlt(_localctx, 2);
				{
				setState(211);
				match(LBRACE);
				setState(213);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 34106604387328L) != 0)) {
					{
					setState(212);
					listaInicializadores();
					}
				}

				setState(215);
				match(RBRACE);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ListaInicializadoresContext extends ParserRuleContext {
		public List<InicializadorContext> inicializador() {
			return getRuleContexts(InicializadorContext.class);
		}
		public InicializadorContext inicializador(int i) {
			return getRuleContext(InicializadorContext.class,i);
		}
		public List<TerminalNode> COMMA() { return getTokens(MOCPParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(MOCPParser.COMMA, i);
		}
		public ListaInicializadoresContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_listaInicializadores; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MOCPListener ) ((MOCPListener)listener).enterListaInicializadores(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MOCPListener ) ((MOCPListener)listener).exitListaInicializadores(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MOCPVisitor ) return ((MOCPVisitor<? extends T>)visitor).visitListaInicializadores(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ListaInicializadoresContext listaInicializadores() throws RecognitionException {
		ListaInicializadoresContext _localctx = new ListaInicializadoresContext(_ctx, getState());
		enterRule(_localctx, 34, RULE_listaInicializadores);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(218);
			inicializador();
			setState(223);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==COMMA) {
				{
				{
				setState(219);
				match(COMMA);
				setState(220);
				inicializador();
				}
				}
				setState(225);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ParametrosDeclContext extends ParserRuleContext {
		public TerminalNode VAZIO() { return getToken(MOCPParser.VAZIO, 0); }
		public List<ParametroContext> parametro() {
			return getRuleContexts(ParametroContext.class);
		}
		public ParametroContext parametro(int i) {
			return getRuleContext(ParametroContext.class,i);
		}
		public List<TerminalNode> COMMA() { return getTokens(MOCPParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(MOCPParser.COMMA, i);
		}
		public ParametrosDeclContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_parametrosDecl; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MOCPListener ) ((MOCPListener)listener).enterParametrosDecl(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MOCPListener ) ((MOCPListener)listener).exitParametrosDecl(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MOCPVisitor ) return ((MOCPVisitor<? extends T>)visitor).visitParametrosDecl(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ParametrosDeclContext parametrosDecl() throws RecognitionException {
		ParametrosDeclContext _localctx = new ParametrosDeclContext(_ctx, getState());
		enterRule(_localctx, 36, RULE_parametrosDecl);
		int _la;
		try {
			setState(236);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,19,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(226);
				match(VAZIO);
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(227);
				parametro();
				setState(232);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==COMMA) {
					{
					{
					setState(228);
					match(COMMA);
					setState(229);
					parametro();
					}
					}
					setState(234);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ParametroContext extends ParserRuleContext {
		public TipoContext tipo() {
			return getRuleContext(TipoContext.class,0);
		}
		public TerminalNode ID() { return getToken(MOCPParser.ID, 0); }
		public DimensoesContext dimensoes() {
			return getRuleContext(DimensoesContext.class,0);
		}
		public ParametroContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_parametro; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MOCPListener ) ((MOCPListener)listener).enterParametro(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MOCPListener ) ((MOCPListener)listener).exitParametro(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MOCPVisitor ) return ((MOCPVisitor<? extends T>)visitor).visitParametro(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ParametroContext parametro() throws RecognitionException {
		ParametroContext _localctx = new ParametroContext(_ctx, getState());
		enterRule(_localctx, 38, RULE_parametro);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(238);
			tipo();
			setState(240);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==ID) {
				{
				setState(239);
				match(ID);
				}
			}

			setState(243);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==LBRACK) {
				{
				setState(242);
				dimensoes();
				}
			}

			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class AtribuicaoContext extends ParserRuleContext {
		public AcessoContext acesso() {
			return getRuleContext(AcessoContext.class,0);
		}
		public TerminalNode ASSIGN() { return getToken(MOCPParser.ASSIGN, 0); }
		public ExprContext expr() {
			return getRuleContext(ExprContext.class,0);
		}
		public AtribuicaoContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_atribuicao; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MOCPListener ) ((MOCPListener)listener).enterAtribuicao(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MOCPListener ) ((MOCPListener)listener).exitAtribuicao(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MOCPVisitor ) return ((MOCPVisitor<? extends T>)visitor).visitAtribuicao(this);
			else return visitor.visitChildren(this);
		}
	}

	public final AtribuicaoContext atribuicao() throws RecognitionException {
		AtribuicaoContext _localctx = new AtribuicaoContext(_ctx, getState());
		enterRule(_localctx, 40, RULE_atribuicao);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(245);
			acesso();
			setState(246);
			match(ASSIGN);
			setState(247);
			expr();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class AcessoContext extends ParserRuleContext {
		public TerminalNode ID() { return getToken(MOCPParser.ID, 0); }
		public List<IndiceContext> indice() {
			return getRuleContexts(IndiceContext.class);
		}
		public IndiceContext indice(int i) {
			return getRuleContext(IndiceContext.class,i);
		}
		public AcessoContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_acesso; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MOCPListener ) ((MOCPListener)listener).enterAcesso(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MOCPListener ) ((MOCPListener)listener).exitAcesso(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MOCPVisitor ) return ((MOCPVisitor<? extends T>)visitor).visitAcesso(this);
			else return visitor.visitChildren(this);
		}
	}

	public final AcessoContext acesso() throws RecognitionException {
		AcessoContext _localctx = new AcessoContext(_ctx, getState());
		enterRule(_localctx, 42, RULE_acesso);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(249);
			match(ID);
			setState(253);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==LBRACK) {
				{
				{
				setState(250);
				indice();
				}
				}
				setState(255);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class IndiceContext extends ParserRuleContext {
		public TerminalNode LBRACK() { return getToken(MOCPParser.LBRACK, 0); }
		public ExprContext expr() {
			return getRuleContext(ExprContext.class,0);
		}
		public TerminalNode RBRACK() { return getToken(MOCPParser.RBRACK, 0); }
		public IndiceContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_indice; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MOCPListener ) ((MOCPListener)listener).enterIndice(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MOCPListener ) ((MOCPListener)listener).exitIndice(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MOCPVisitor ) return ((MOCPVisitor<? extends T>)visitor).visitIndice(this);
			else return visitor.visitChildren(this);
		}
	}

	public final IndiceContext indice() throws RecognitionException {
		IndiceContext _localctx = new IndiceContext(_ctx, getState());
		enterRule(_localctx, 44, RULE_indice);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(256);
			match(LBRACK);
			setState(257);
			expr();
			setState(258);
			match(RBRACK);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ChamadaFuncaoContext extends ParserRuleContext {
		public NomeFuncaoContext nomeFuncao() {
			return getRuleContext(NomeFuncaoContext.class,0);
		}
		public TerminalNode LPAREN() { return getToken(MOCPParser.LPAREN, 0); }
		public TerminalNode RPAREN() { return getToken(MOCPParser.RPAREN, 0); }
		public ArgumentosContext argumentos() {
			return getRuleContext(ArgumentosContext.class,0);
		}
		public ChamadaFuncaoContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_chamadaFuncao; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MOCPListener ) ((MOCPListener)listener).enterChamadaFuncao(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MOCPListener ) ((MOCPListener)listener).exitChamadaFuncao(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MOCPVisitor ) return ((MOCPVisitor<? extends T>)visitor).visitChamadaFuncao(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ChamadaFuncaoContext chamadaFuncao() throws RecognitionException {
		ChamadaFuncaoContext _localctx = new ChamadaFuncaoContext(_ctx, getState());
		enterRule(_localctx, 46, RULE_chamadaFuncao);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(260);
			nomeFuncao();
			setState(261);
			match(LPAREN);
			setState(263);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 34089424518144L) != 0)) {
				{
				setState(262);
				argumentos();
				}
			}

			setState(265);
			match(RPAREN);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class NomeFuncaoContext extends ParserRuleContext {
		public TerminalNode ID() { return getToken(MOCPParser.ID, 0); }
		public TerminalNode LER() { return getToken(MOCPParser.LER, 0); }
		public TerminalNode LERC() { return getToken(MOCPParser.LERC, 0); }
		public TerminalNode LERS() { return getToken(MOCPParser.LERS, 0); }
		public TerminalNode ESCREVER() { return getToken(MOCPParser.ESCREVER, 0); }
		public TerminalNode ESCREVERC() { return getToken(MOCPParser.ESCREVERC, 0); }
		public TerminalNode ESCREVERV() { return getToken(MOCPParser.ESCREVERV, 0); }
		public TerminalNode ESCREVERS() { return getToken(MOCPParser.ESCREVERS, 0); }
		public NomeFuncaoContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_nomeFuncao; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MOCPListener ) ((MOCPListener)listener).enterNomeFuncao(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MOCPListener ) ((MOCPListener)listener).exitNomeFuncao(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MOCPVisitor ) return ((MOCPVisitor<? extends T>)visitor).visitNomeFuncao(this);
			else return visitor.visitChildren(this);
		}
	}

	public final NomeFuncaoContext nomeFuncao() throws RecognitionException {
		NomeFuncaoContext _localctx = new NomeFuncaoContext(_ctx, getState());
		enterRule(_localctx, 48, RULE_nomeFuncao);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(267);
			_la = _input.LA(1);
			if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 17592186174464L) != 0)) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ArgumentosContext extends ParserRuleContext {
		public List<ExprContext> expr() {
			return getRuleContexts(ExprContext.class);
		}
		public ExprContext expr(int i) {
			return getRuleContext(ExprContext.class,i);
		}
		public List<TerminalNode> COMMA() { return getTokens(MOCPParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(MOCPParser.COMMA, i);
		}
		public ArgumentosContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_argumentos; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MOCPListener ) ((MOCPListener)listener).enterArgumentos(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MOCPListener ) ((MOCPListener)listener).exitArgumentos(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MOCPVisitor ) return ((MOCPVisitor<? extends T>)visitor).visitArgumentos(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ArgumentosContext argumentos() throws RecognitionException {
		ArgumentosContext _localctx = new ArgumentosContext(_ctx, getState());
		enterRule(_localctx, 50, RULE_argumentos);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(269);
			expr();
			setState(274);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==COMMA) {
				{
				{
				setState(270);
				match(COMMA);
				setState(271);
				expr();
				}
				}
				setState(276);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class CondicaoContext extends ParserRuleContext {
		public ExprContext expr() {
			return getRuleContext(ExprContext.class,0);
		}
		public CondicaoContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_condicao; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MOCPListener ) ((MOCPListener)listener).enterCondicao(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MOCPListener ) ((MOCPListener)listener).exitCondicao(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MOCPVisitor ) return ((MOCPVisitor<? extends T>)visitor).visitCondicao(this);
			else return visitor.visitChildren(this);
		}
	}

	public final CondicaoContext condicao() throws RecognitionException {
		CondicaoContext _localctx = new CondicaoContext(_ctx, getState());
		enterRule(_localctx, 52, RULE_condicao);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(277);
			expr();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ExprContext extends ParserRuleContext {
		public OrExprContext orExpr() {
			return getRuleContext(OrExprContext.class,0);
		}
		public ExprContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_expr; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MOCPListener ) ((MOCPListener)listener).enterExpr(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MOCPListener ) ((MOCPListener)listener).exitExpr(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MOCPVisitor ) return ((MOCPVisitor<? extends T>)visitor).visitExpr(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ExprContext expr() throws RecognitionException {
		ExprContext _localctx = new ExprContext(_ctx, getState());
		enterRule(_localctx, 54, RULE_expr);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(279);
			orExpr();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class OrExprContext extends ParserRuleContext {
		public List<AndExprContext> andExpr() {
			return getRuleContexts(AndExprContext.class);
		}
		public AndExprContext andExpr(int i) {
			return getRuleContext(AndExprContext.class,i);
		}
		public List<TerminalNode> OR() { return getTokens(MOCPParser.OR); }
		public TerminalNode OR(int i) {
			return getToken(MOCPParser.OR, i);
		}
		public OrExprContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_orExpr; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MOCPListener ) ((MOCPListener)listener).enterOrExpr(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MOCPListener ) ((MOCPListener)listener).exitOrExpr(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MOCPVisitor ) return ((MOCPVisitor<? extends T>)visitor).visitOrExpr(this);
			else return visitor.visitChildren(this);
		}
	}

	public final OrExprContext orExpr() throws RecognitionException {
		OrExprContext _localctx = new OrExprContext(_ctx, getState());
		enterRule(_localctx, 56, RULE_orExpr);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(281);
			andExpr();
			setState(286);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==OR) {
				{
				{
				setState(282);
				match(OR);
				setState(283);
				andExpr();
				}
				}
				setState(288);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class AndExprContext extends ParserRuleContext {
		public List<EqualityExprContext> equalityExpr() {
			return getRuleContexts(EqualityExprContext.class);
		}
		public EqualityExprContext equalityExpr(int i) {
			return getRuleContext(EqualityExprContext.class,i);
		}
		public List<TerminalNode> AND() { return getTokens(MOCPParser.AND); }
		public TerminalNode AND(int i) {
			return getToken(MOCPParser.AND, i);
		}
		public AndExprContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_andExpr; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MOCPListener ) ((MOCPListener)listener).enterAndExpr(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MOCPListener ) ((MOCPListener)listener).exitAndExpr(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MOCPVisitor ) return ((MOCPVisitor<? extends T>)visitor).visitAndExpr(this);
			else return visitor.visitChildren(this);
		}
	}

	public final AndExprContext andExpr() throws RecognitionException {
		AndExprContext _localctx = new AndExprContext(_ctx, getState());
		enterRule(_localctx, 58, RULE_andExpr);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(289);
			equalityExpr();
			setState(294);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==AND) {
				{
				{
				setState(290);
				match(AND);
				setState(291);
				equalityExpr();
				}
				}
				setState(296);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class EqualityExprContext extends ParserRuleContext {
		public List<RelationalExprContext> relationalExpr() {
			return getRuleContexts(RelationalExprContext.class);
		}
		public RelationalExprContext relationalExpr(int i) {
			return getRuleContext(RelationalExprContext.class,i);
		}
		public List<TerminalNode> EQ() { return getTokens(MOCPParser.EQ); }
		public TerminalNode EQ(int i) {
			return getToken(MOCPParser.EQ, i);
		}
		public List<TerminalNode> NEQ() { return getTokens(MOCPParser.NEQ); }
		public TerminalNode NEQ(int i) {
			return getToken(MOCPParser.NEQ, i);
		}
		public EqualityExprContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_equalityExpr; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MOCPListener ) ((MOCPListener)listener).enterEqualityExpr(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MOCPListener ) ((MOCPListener)listener).exitEqualityExpr(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MOCPVisitor ) return ((MOCPVisitor<? extends T>)visitor).visitEqualityExpr(this);
			else return visitor.visitChildren(this);
		}
	}

	public final EqualityExprContext equalityExpr() throws RecognitionException {
		EqualityExprContext _localctx = new EqualityExprContext(_ctx, getState());
		enterRule(_localctx, 60, RULE_equalityExpr);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(297);
			relationalExpr();
			setState(302);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==EQ || _la==NEQ) {
				{
				{
				setState(298);
				_la = _input.LA(1);
				if ( !(_la==EQ || _la==NEQ) ) {
				_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				setState(299);
				relationalExpr();
				}
				}
				setState(304);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class RelationalExprContext extends ParserRuleContext {
		public List<AdditiveExprContext> additiveExpr() {
			return getRuleContexts(AdditiveExprContext.class);
		}
		public AdditiveExprContext additiveExpr(int i) {
			return getRuleContext(AdditiveExprContext.class,i);
		}
		public List<TerminalNode> LT() { return getTokens(MOCPParser.LT); }
		public TerminalNode LT(int i) {
			return getToken(MOCPParser.LT, i);
		}
		public List<TerminalNode> LE() { return getTokens(MOCPParser.LE); }
		public TerminalNode LE(int i) {
			return getToken(MOCPParser.LE, i);
		}
		public List<TerminalNode> GT() { return getTokens(MOCPParser.GT); }
		public TerminalNode GT(int i) {
			return getToken(MOCPParser.GT, i);
		}
		public List<TerminalNode> GE() { return getTokens(MOCPParser.GE); }
		public TerminalNode GE(int i) {
			return getToken(MOCPParser.GE, i);
		}
		public RelationalExprContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_relationalExpr; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MOCPListener ) ((MOCPListener)listener).enterRelationalExpr(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MOCPListener ) ((MOCPListener)listener).exitRelationalExpr(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MOCPVisitor ) return ((MOCPVisitor<? extends T>)visitor).visitRelationalExpr(this);
			else return visitor.visitChildren(this);
		}
	}

	public final RelationalExprContext relationalExpr() throws RecognitionException {
		RelationalExprContext _localctx = new RelationalExprContext(_ctx, getState());
		enterRule(_localctx, 62, RULE_relationalExpr);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(305);
			additiveExpr();
			setState(310);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 62914560L) != 0)) {
				{
				{
				setState(306);
				_la = _input.LA(1);
				if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 62914560L) != 0)) ) {
				_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				setState(307);
				additiveExpr();
				}
				}
				setState(312);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class AdditiveExprContext extends ParserRuleContext {
		public List<MultiplicativeExprContext> multiplicativeExpr() {
			return getRuleContexts(MultiplicativeExprContext.class);
		}
		public MultiplicativeExprContext multiplicativeExpr(int i) {
			return getRuleContext(MultiplicativeExprContext.class,i);
		}
		public List<TerminalNode> PLUS() { return getTokens(MOCPParser.PLUS); }
		public TerminalNode PLUS(int i) {
			return getToken(MOCPParser.PLUS, i);
		}
		public List<TerminalNode> MINUS() { return getTokens(MOCPParser.MINUS); }
		public TerminalNode MINUS(int i) {
			return getToken(MOCPParser.MINUS, i);
		}
		public AdditiveExprContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_additiveExpr; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MOCPListener ) ((MOCPListener)listener).enterAdditiveExpr(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MOCPListener ) ((MOCPListener)listener).exitAdditiveExpr(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MOCPVisitor ) return ((MOCPVisitor<? extends T>)visitor).visitAdditiveExpr(this);
			else return visitor.visitChildren(this);
		}
	}

	public final AdditiveExprContext additiveExpr() throws RecognitionException {
		AdditiveExprContext _localctx = new AdditiveExprContext(_ctx, getState());
		enterRule(_localctx, 64, RULE_additiveExpr);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(313);
			multiplicativeExpr();
			setState(318);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==PLUS || _la==MINUS) {
				{
				{
				setState(314);
				_la = _input.LA(1);
				if ( !(_la==PLUS || _la==MINUS) ) {
				_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				setState(315);
				multiplicativeExpr();
				}
				}
				setState(320);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class MultiplicativeExprContext extends ParserRuleContext {
		public List<UnaryExprContext> unaryExpr() {
			return getRuleContexts(UnaryExprContext.class);
		}
		public UnaryExprContext unaryExpr(int i) {
			return getRuleContext(UnaryExprContext.class,i);
		}
		public List<TerminalNode> MULT() { return getTokens(MOCPParser.MULT); }
		public TerminalNode MULT(int i) {
			return getToken(MOCPParser.MULT, i);
		}
		public List<TerminalNode> DIV() { return getTokens(MOCPParser.DIV); }
		public TerminalNode DIV(int i) {
			return getToken(MOCPParser.DIV, i);
		}
		public List<TerminalNode> MOD() { return getTokens(MOCPParser.MOD); }
		public TerminalNode MOD(int i) {
			return getToken(MOCPParser.MOD, i);
		}
		public MultiplicativeExprContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_multiplicativeExpr; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MOCPListener ) ((MOCPListener)listener).enterMultiplicativeExpr(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MOCPListener ) ((MOCPListener)listener).exitMultiplicativeExpr(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MOCPVisitor ) return ((MOCPVisitor<? extends T>)visitor).visitMultiplicativeExpr(this);
			else return visitor.visitChildren(this);
		}
	}

	public final MultiplicativeExprContext multiplicativeExpr() throws RecognitionException {
		MultiplicativeExprContext _localctx = new MultiplicativeExprContext(_ctx, getState());
		enterRule(_localctx, 66, RULE_multiplicativeExpr);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(321);
			unaryExpr();
			setState(326);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 3758096384L) != 0)) {
				{
				{
				setState(322);
				_la = _input.LA(1);
				if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 3758096384L) != 0)) ) {
				_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				setState(323);
				unaryExpr();
				}
				}
				setState(328);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class UnaryExprContext extends ParserRuleContext {
		public TerminalNode NOT() { return getToken(MOCPParser.NOT, 0); }
		public UnaryExprContext unaryExpr() {
			return getRuleContext(UnaryExprContext.class,0);
		}
		public TerminalNode MINUS() { return getToken(MOCPParser.MINUS, 0); }
		public CastExprContext castExpr() {
			return getRuleContext(CastExprContext.class,0);
		}
		public UnaryExprContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_unaryExpr; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MOCPListener ) ((MOCPListener)listener).enterUnaryExpr(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MOCPListener ) ((MOCPListener)listener).exitUnaryExpr(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MOCPVisitor ) return ((MOCPVisitor<? extends T>)visitor).visitUnaryExpr(this);
			else return visitor.visitChildren(this);
		}
	}

	public final UnaryExprContext unaryExpr() throws RecognitionException {
		UnaryExprContext _localctx = new UnaryExprContext(_ctx, getState());
		enterRule(_localctx, 68, RULE_unaryExpr);
		try {
			setState(334);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case NOT:
				enterOuterAlt(_localctx, 1);
				{
				setState(329);
				match(NOT);
				setState(330);
				unaryExpr();
				}
				break;
			case MINUS:
				enterOuterAlt(_localctx, 2);
				{
				setState(331);
				match(MINUS);
				setState(332);
				unaryExpr();
				}
				break;
			case LER:
			case LERC:
			case LERS:
			case ESCREVER:
			case ESCREVERC:
			case ESCREVERV:
			case ESCREVERS:
			case LPAREN:
			case INT_LITERAL:
			case REAL_LITERAL:
			case STRING_LITERAL:
			case CHAR_LITERAL:
			case ID:
				enterOuterAlt(_localctx, 3);
				{
				setState(333);
				castExpr();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class CastExprContext extends ParserRuleContext {
		public TerminalNode LPAREN() { return getToken(MOCPParser.LPAREN, 0); }
		public TipoBaseContext tipoBase() {
			return getRuleContext(TipoBaseContext.class,0);
		}
		public TerminalNode RPAREN() { return getToken(MOCPParser.RPAREN, 0); }
		public UnaryExprContext unaryExpr() {
			return getRuleContext(UnaryExprContext.class,0);
		}
		public PrimaryExprContext primaryExpr() {
			return getRuleContext(PrimaryExprContext.class,0);
		}
		public CastExprContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_castExpr; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MOCPListener ) ((MOCPListener)listener).enterCastExpr(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MOCPListener ) ((MOCPListener)listener).exitCastExpr(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MOCPVisitor ) return ((MOCPVisitor<? extends T>)visitor).visitCastExpr(this);
			else return visitor.visitChildren(this);
		}
	}

	public final CastExprContext castExpr() throws RecognitionException {
		CastExprContext _localctx = new CastExprContext(_ctx, getState());
		enterRule(_localctx, 70, RULE_castExpr);
		try {
			setState(342);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,32,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(336);
				match(LPAREN);
				setState(337);
				tipoBase();
				setState(338);
				match(RPAREN);
				setState(339);
				unaryExpr();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(341);
				primaryExpr();
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class PrimaryExprContext extends ParserRuleContext {
		public LiteralContext literal() {
			return getRuleContext(LiteralContext.class,0);
		}
		public AcessoContext acesso() {
			return getRuleContext(AcessoContext.class,0);
		}
		public ChamadaFuncaoContext chamadaFuncao() {
			return getRuleContext(ChamadaFuncaoContext.class,0);
		}
		public TerminalNode LPAREN() { return getToken(MOCPParser.LPAREN, 0); }
		public ExprContext expr() {
			return getRuleContext(ExprContext.class,0);
		}
		public TerminalNode RPAREN() { return getToken(MOCPParser.RPAREN, 0); }
		public PrimaryExprContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_primaryExpr; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MOCPListener ) ((MOCPListener)listener).enterPrimaryExpr(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MOCPListener ) ((MOCPListener)listener).exitPrimaryExpr(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MOCPVisitor ) return ((MOCPVisitor<? extends T>)visitor).visitPrimaryExpr(this);
			else return visitor.visitChildren(this);
		}
	}

	public final PrimaryExprContext primaryExpr() throws RecognitionException {
		PrimaryExprContext _localctx = new PrimaryExprContext(_ctx, getState());
		enterRule(_localctx, 72, RULE_primaryExpr);
		try {
			setState(351);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,33,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(344);
				literal();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(345);
				acesso();
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(346);
				chamadaFuncao();
				}
				break;
			case 4:
				enterOuterAlt(_localctx, 4);
				{
				setState(347);
				match(LPAREN);
				setState(348);
				expr();
				setState(349);
				match(RPAREN);
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class LiteralContext extends ParserRuleContext {
		public TerminalNode INT_LITERAL() { return getToken(MOCPParser.INT_LITERAL, 0); }
		public TerminalNode REAL_LITERAL() { return getToken(MOCPParser.REAL_LITERAL, 0); }
		public TerminalNode STRING_LITERAL() { return getToken(MOCPParser.STRING_LITERAL, 0); }
		public TerminalNode CHAR_LITERAL() { return getToken(MOCPParser.CHAR_LITERAL, 0); }
		public LiteralContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_literal; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MOCPListener ) ((MOCPListener)listener).enterLiteral(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MOCPListener ) ((MOCPListener)listener).exitLiteral(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MOCPVisitor ) return ((MOCPVisitor<? extends T>)visitor).visitLiteral(this);
			else return visitor.visitChildren(this);
		}
	}

	public final LiteralContext literal() throws RecognitionException {
		LiteralContext _localctx = new LiteralContext(_ctx, getState());
		enterRule(_localctx, 74, RULE_literal);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(353);
			_la = _input.LA(1);
			if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 16492674416640L) != 0)) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class TipoContext extends ParserRuleContext {
		public TipoBaseContext tipoBase() {
			return getRuleContext(TipoBaseContext.class,0);
		}
		public TipoContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_tipo; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MOCPListener ) ((MOCPListener)listener).enterTipo(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MOCPListener ) ((MOCPListener)listener).exitTipo(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MOCPVisitor ) return ((MOCPVisitor<? extends T>)visitor).visitTipo(this);
			else return visitor.visitChildren(this);
		}
	}

	public final TipoContext tipo() throws RecognitionException {
		TipoContext _localctx = new TipoContext(_ctx, getState());
		enterRule(_localctx, 76, RULE_tipo);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(355);
			tipoBase();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class TipoBaseContext extends ParserRuleContext {
		public TerminalNode INTEIRO() { return getToken(MOCPParser.INTEIRO, 0); }
		public TerminalNode REAL() { return getToken(MOCPParser.REAL, 0); }
		public TerminalNode VAZIO() { return getToken(MOCPParser.VAZIO, 0); }
		public TipoBaseContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_tipoBase; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MOCPListener ) ((MOCPListener)listener).enterTipoBase(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MOCPListener ) ((MOCPListener)listener).exitTipoBase(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MOCPVisitor ) return ((MOCPVisitor<? extends T>)visitor).visitTipoBase(this);
			else return visitor.visitChildren(this);
		}
	}

	public final TipoBaseContext tipoBase() throws RecognitionException {
		TipoBaseContext _localctx = new TipoBaseContext(_ctx, getState());
		enterRule(_localctx, 78, RULE_tipoBase);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(357);
			_la = _input.LA(1);
			if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 14L) != 0)) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static final String _serializedATN =
		"\u0004\u0001?\u0168\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001\u0002"+
		"\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004\u0007\u0004\u0002"+
		"\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002\u0007\u0007\u0007\u0002"+
		"\b\u0007\b\u0002\t\u0007\t\u0002\n\u0007\n\u0002\u000b\u0007\u000b\u0002"+
		"\f\u0007\f\u0002\r\u0007\r\u0002\u000e\u0007\u000e\u0002\u000f\u0007\u000f"+
		"\u0002\u0010\u0007\u0010\u0002\u0011\u0007\u0011\u0002\u0012\u0007\u0012"+
		"\u0002\u0013\u0007\u0013\u0002\u0014\u0007\u0014\u0002\u0015\u0007\u0015"+
		"\u0002\u0016\u0007\u0016\u0002\u0017\u0007\u0017\u0002\u0018\u0007\u0018"+
		"\u0002\u0019\u0007\u0019\u0002\u001a\u0007\u001a\u0002\u001b\u0007\u001b"+
		"\u0002\u001c\u0007\u001c\u0002\u001d\u0007\u001d\u0002\u001e\u0007\u001e"+
		"\u0002\u001f\u0007\u001f\u0002 \u0007 \u0002!\u0007!\u0002\"\u0007\"\u0002"+
		"#\u0007#\u0002$\u0007$\u0002%\u0007%\u0002&\u0007&\u0002\'\u0007\'\u0001"+
		"\u0000\u0005\u0000R\b\u0000\n\u0000\f\u0000U\t\u0000\u0001\u0000\u0005"+
		"\u0000X\b\u0000\n\u0000\f\u0000[\t\u0000\u0001\u0000\u0004\u0000^\b\u0000"+
		"\u000b\u0000\f\u0000_\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001"+
		"\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0002"+
		"\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002"+
		"\u0001\u0003\u0001\u0003\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0005"+
		"\u0001\u0005\u0005\u0005y\b\u0005\n\u0005\f\u0005|\t\u0005\u0001\u0005"+
		"\u0001\u0005\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006"+
		"\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006"+
		"\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006"+
		"\u0003\u0006\u0091\b\u0006\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007"+
		"\u0001\u0007\u0001\u0007\u0001\u0007\u0003\u0007\u009a\b\u0007\u0001\b"+
		"\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\t\u0001\t\u0001\t\u0003"+
		"\t\u00a5\b\t\u0001\t\u0001\t\u0003\t\u00a9\b\t\u0001\t\u0001\t\u0003\t"+
		"\u00ad\b\t\u0001\t\u0001\t\u0001\t\u0001\n\u0001\n\u0003\n\u00b4\b\n\u0001"+
		"\u000b\u0001\u000b\u0001\f\u0001\f\u0003\f\u00ba\b\f\u0001\r\u0001\r\u0001"+
		"\r\u0001\r\u0005\r\u00c0\b\r\n\r\f\r\u00c3\t\r\u0001\u000e\u0001\u000e"+
		"\u0003\u000e\u00c7\b\u000e\u0001\u000e\u0001\u000e\u0003\u000e\u00cb\b"+
		"\u000e\u0001\u000f\u0001\u000f\u0003\u000f\u00cf\b\u000f\u0001\u000f\u0001"+
		"\u000f\u0001\u0010\u0001\u0010\u0001\u0010\u0003\u0010\u00d6\b\u0010\u0001"+
		"\u0010\u0003\u0010\u00d9\b\u0010\u0001\u0011\u0001\u0011\u0001\u0011\u0005"+
		"\u0011\u00de\b\u0011\n\u0011\f\u0011\u00e1\t\u0011\u0001\u0012\u0001\u0012"+
		"\u0001\u0012\u0001\u0012\u0005\u0012\u00e7\b\u0012\n\u0012\f\u0012\u00ea"+
		"\t\u0012\u0001\u0012\u0003\u0012\u00ed\b\u0012\u0001\u0013\u0001\u0013"+
		"\u0003\u0013\u00f1\b\u0013\u0001\u0013\u0003\u0013\u00f4\b\u0013\u0001"+
		"\u0014\u0001\u0014\u0001\u0014\u0001\u0014\u0001\u0015\u0001\u0015\u0005"+
		"\u0015\u00fc\b\u0015\n\u0015\f\u0015\u00ff\t\u0015\u0001\u0016\u0001\u0016"+
		"\u0001\u0016\u0001\u0016\u0001\u0017\u0001\u0017\u0001\u0017\u0003\u0017"+
		"\u0108\b\u0017\u0001\u0017\u0001\u0017\u0001\u0018\u0001\u0018\u0001\u0019"+
		"\u0001\u0019\u0001\u0019\u0005\u0019\u0111\b\u0019\n\u0019\f\u0019\u0114"+
		"\t\u0019\u0001\u001a\u0001\u001a\u0001\u001b\u0001\u001b\u0001\u001c\u0001"+
		"\u001c\u0001\u001c\u0005\u001c\u011d\b\u001c\n\u001c\f\u001c\u0120\t\u001c"+
		"\u0001\u001d\u0001\u001d\u0001\u001d\u0005\u001d\u0125\b\u001d\n\u001d"+
		"\f\u001d\u0128\t\u001d\u0001\u001e\u0001\u001e\u0001\u001e\u0005\u001e"+
		"\u012d\b\u001e\n\u001e\f\u001e\u0130\t\u001e\u0001\u001f\u0001\u001f\u0001"+
		"\u001f\u0005\u001f\u0135\b\u001f\n\u001f\f\u001f\u0138\t\u001f\u0001 "+
		"\u0001 \u0001 \u0005 \u013d\b \n \f \u0140\t \u0001!\u0001!\u0001!\u0005"+
		"!\u0145\b!\n!\f!\u0148\t!\u0001\"\u0001\"\u0001\"\u0001\"\u0001\"\u0003"+
		"\"\u014f\b\"\u0001#\u0001#\u0001#\u0001#\u0001#\u0001#\u0003#\u0157\b"+
		"#\u0001$\u0001$\u0001$\u0001$\u0001$\u0001$\u0001$\u0003$\u0160\b$\u0001"+
		"%\u0001%\u0001&\u0001&\u0001\'\u0001\'\u0001\'\u0000\u0000(\u0000\u0002"+
		"\u0004\u0006\b\n\f\u000e\u0010\u0012\u0014\u0016\u0018\u001a\u001c\u001e"+
		" \"$&(*,.02468:<>@BDFHJLN\u0000\b\u0002\u0000\u0004\u0004,,\u0002\u0000"+
		"\n\u0010,,\u0001\u0000\u0014\u0015\u0001\u0000\u0016\u0019\u0001\u0000"+
		"\u001b\u001c\u0001\u0000\u001d\u001f\u0001\u0000(+\u0001\u0000\u0001\u0003"+
		"\u016c\u0000S\u0001\u0000\u0000\u0000\u0002c\u0001\u0000\u0000\u0000\u0004"+
		"j\u0001\u0000\u0000\u0000\u0006q\u0001\u0000\u0000\u0000\bs\u0001\u0000"+
		"\u0000\u0000\nv\u0001\u0000\u0000\u0000\f\u0090\u0001\u0000\u0000\u0000"+
		"\u000e\u0092\u0001\u0000\u0000\u0000\u0010\u009b\u0001\u0000\u0000\u0000"+
		"\u0012\u00a1\u0001\u0000\u0000\u0000\u0014\u00b3\u0001\u0000\u0000\u0000"+
		"\u0016\u00b5\u0001\u0000\u0000\u0000\u0018\u00b7\u0001\u0000\u0000\u0000"+
		"\u001a\u00bb\u0001\u0000\u0000\u0000\u001c\u00c4\u0001\u0000\u0000\u0000"+
		"\u001e\u00cc\u0001\u0000\u0000\u0000 \u00d8\u0001\u0000\u0000\u0000\""+
		"\u00da\u0001\u0000\u0000\u0000$\u00ec\u0001\u0000\u0000\u0000&\u00ee\u0001"+
		"\u0000\u0000\u0000(\u00f5\u0001\u0000\u0000\u0000*\u00f9\u0001\u0000\u0000"+
		"\u0000,\u0100\u0001\u0000\u0000\u0000.\u0104\u0001\u0000\u0000\u00000"+
		"\u010b\u0001\u0000\u0000\u00002\u010d\u0001\u0000\u0000\u00004\u0115\u0001"+
		"\u0000\u0000\u00006\u0117\u0001\u0000\u0000\u00008\u0119\u0001\u0000\u0000"+
		"\u0000:\u0121\u0001\u0000\u0000\u0000<\u0129\u0001\u0000\u0000\u0000>"+
		"\u0131\u0001\u0000\u0000\u0000@\u0139\u0001\u0000\u0000\u0000B\u0141\u0001"+
		"\u0000\u0000\u0000D\u014e\u0001\u0000\u0000\u0000F\u0156\u0001\u0000\u0000"+
		"\u0000H\u015f\u0001\u0000\u0000\u0000J\u0161\u0001\u0000\u0000\u0000L"+
		"\u0163\u0001\u0000\u0000\u0000N\u0165\u0001\u0000\u0000\u0000PR\u0003"+
		"\u0002\u0001\u0000QP\u0001\u0000\u0000\u0000RU\u0001\u0000\u0000\u0000"+
		"SQ\u0001\u0000\u0000\u0000ST\u0001\u0000\u0000\u0000TY\u0001\u0000\u0000"+
		"\u0000US\u0001\u0000\u0000\u0000VX\u0003\b\u0004\u0000WV\u0001\u0000\u0000"+
		"\u0000X[\u0001\u0000\u0000\u0000YW\u0001\u0000\u0000\u0000YZ\u0001\u0000"+
		"\u0000\u0000Z]\u0001\u0000\u0000\u0000[Y\u0001\u0000\u0000\u0000\\^\u0003"+
		"\u0004\u0002\u0000]\\\u0001\u0000\u0000\u0000^_\u0001\u0000\u0000\u0000"+
		"_]\u0001\u0000\u0000\u0000_`\u0001\u0000\u0000\u0000`a\u0001\u0000\u0000"+
		"\u0000ab\u0005\u0000\u0000\u0001b\u0001\u0001\u0000\u0000\u0000cd\u0003"+
		"L&\u0000de\u0003\u0006\u0003\u0000ef\u0005 \u0000\u0000fg\u0003$\u0012"+
		"\u0000gh\u0005!\u0000\u0000hi\u0005&\u0000\u0000i\u0003\u0001\u0000\u0000"+
		"\u0000jk\u0003L&\u0000kl\u0003\u0006\u0003\u0000lm\u0005 \u0000\u0000"+
		"mn\u0003$\u0012\u0000no\u0005!\u0000\u0000op\u0003\n\u0005\u0000p\u0005"+
		"\u0001\u0000\u0000\u0000qr\u0007\u0000\u0000\u0000r\u0007\u0001\u0000"+
		"\u0000\u0000st\u0003\u001a\r\u0000tu\u0005&\u0000\u0000u\t\u0001\u0000"+
		"\u0000\u0000vz\u0005\"\u0000\u0000wy\u0003\f\u0006\u0000xw\u0001\u0000"+
		"\u0000\u0000y|\u0001\u0000\u0000\u0000zx\u0001\u0000\u0000\u0000z{\u0001"+
		"\u0000\u0000\u0000{}\u0001\u0000\u0000\u0000|z\u0001\u0000\u0000\u0000"+
		"}~\u0005#\u0000\u0000~\u000b\u0001\u0000\u0000\u0000\u007f\u0080\u0003"+
		"\u001a\r\u0000\u0080\u0081\u0005&\u0000\u0000\u0081\u0091\u0001\u0000"+
		"\u0000\u0000\u0082\u0083\u0003(\u0014\u0000\u0083\u0084\u0005&\u0000\u0000"+
		"\u0084\u0091\u0001\u0000\u0000\u0000\u0085\u0086\u0003.\u0017\u0000\u0086"+
		"\u0087\u0005&\u0000\u0000\u0087\u0091\u0001\u0000\u0000\u0000\u0088\u0089"+
		"\u0003\u0018\f\u0000\u0089\u008a\u0005&\u0000\u0000\u008a\u0091\u0001"+
		"\u0000\u0000\u0000\u008b\u0091\u0003\u000e\u0007\u0000\u008c\u0091\u0003"+
		"\u0010\b\u0000\u008d\u0091\u0003\u0012\t\u0000\u008e\u0091\u0003\n\u0005"+
		"\u0000\u008f\u0091\u0005&\u0000\u0000\u0090\u007f\u0001\u0000\u0000\u0000"+
		"\u0090\u0082\u0001\u0000\u0000\u0000\u0090\u0085\u0001\u0000\u0000\u0000"+
		"\u0090\u0088\u0001\u0000\u0000\u0000\u0090\u008b\u0001\u0000\u0000\u0000"+
		"\u0090\u008c\u0001\u0000\u0000\u0000\u0090\u008d\u0001\u0000\u0000\u0000"+
		"\u0090\u008e\u0001\u0000\u0000\u0000\u0090\u008f\u0001\u0000\u0000\u0000"+
		"\u0091\r\u0001\u0000\u0000\u0000\u0092\u0093\u0005\u0005\u0000\u0000\u0093"+
		"\u0094\u0005 \u0000\u0000\u0094\u0095\u00034\u001a\u0000\u0095\u0096\u0005"+
		"!\u0000\u0000\u0096\u0099\u0003\n\u0005\u0000\u0097\u0098\u0005\u0006"+
		"\u0000\u0000\u0098\u009a\u0003\n\u0005\u0000\u0099\u0097\u0001\u0000\u0000"+
		"\u0000\u0099\u009a\u0001\u0000\u0000\u0000\u009a\u000f\u0001\u0000\u0000"+
		"\u0000\u009b\u009c\u0005\u0007\u0000\u0000\u009c\u009d\u0005 \u0000\u0000"+
		"\u009d\u009e\u00034\u001a\u0000\u009e\u009f\u0005!\u0000\u0000\u009f\u00a0"+
		"\u0003\n\u0005\u0000\u00a0\u0011\u0001\u0000\u0000\u0000\u00a1\u00a2\u0005"+
		"\b\u0000\u0000\u00a2\u00a4\u0005 \u0000\u0000\u00a3\u00a5\u0003\u0014"+
		"\n\u0000\u00a4\u00a3\u0001\u0000\u0000\u0000\u00a4\u00a5\u0001\u0000\u0000"+
		"\u0000\u00a5\u00a6\u0001\u0000\u0000\u0000\u00a6\u00a8\u0005&\u0000\u0000"+
		"\u00a7\u00a9\u00034\u001a\u0000\u00a8\u00a7\u0001\u0000\u0000\u0000\u00a8"+
		"\u00a9\u0001\u0000\u0000\u0000\u00a9\u00aa\u0001\u0000\u0000\u0000\u00aa"+
		"\u00ac\u0005&\u0000\u0000\u00ab\u00ad\u0003\u0016\u000b\u0000\u00ac\u00ab"+
		"\u0001\u0000\u0000\u0000\u00ac\u00ad\u0001\u0000\u0000\u0000\u00ad\u00ae"+
		"\u0001\u0000\u0000\u0000\u00ae\u00af\u0005!\u0000\u0000\u00af\u00b0\u0003"+
		"\n\u0005\u0000\u00b0\u0013\u0001\u0000\u0000\u0000\u00b1\u00b4\u0003("+
		"\u0014\u0000\u00b2\u00b4\u0003\u001a\r\u0000\u00b3\u00b1\u0001\u0000\u0000"+
		"\u0000\u00b3\u00b2\u0001\u0000\u0000\u0000\u00b4\u0015\u0001\u0000\u0000"+
		"\u0000\u00b5\u00b6\u0003(\u0014\u0000\u00b6\u0017\u0001\u0000\u0000\u0000"+
		"\u00b7\u00b9\u0005\t\u0000\u0000\u00b8\u00ba\u00036\u001b\u0000\u00b9"+
		"\u00b8\u0001\u0000\u0000\u0000\u00b9\u00ba\u0001\u0000\u0000\u0000\u00ba"+
		"\u0019\u0001\u0000\u0000\u0000\u00bb\u00bc\u0003L&\u0000\u00bc\u00c1\u0003"+
		"\u001c\u000e\u0000\u00bd\u00be\u0005\'\u0000\u0000\u00be\u00c0\u0003\u001c"+
		"\u000e\u0000\u00bf\u00bd\u0001\u0000\u0000\u0000\u00c0\u00c3\u0001\u0000"+
		"\u0000\u0000\u00c1\u00bf\u0001\u0000\u0000\u0000\u00c1\u00c2\u0001\u0000"+
		"\u0000\u0000\u00c2\u001b\u0001\u0000\u0000\u0000\u00c3\u00c1\u0001\u0000"+
		"\u0000\u0000\u00c4\u00c6\u0005,\u0000\u0000\u00c5\u00c7\u0003\u001e\u000f"+
		"\u0000\u00c6\u00c5\u0001\u0000\u0000\u0000\u00c6\u00c7\u0001\u0000\u0000"+
		"\u0000\u00c7\u00ca\u0001\u0000\u0000\u0000\u00c8\u00c9\u0005\u001a\u0000"+
		"\u0000\u00c9\u00cb\u0003 \u0010\u0000\u00ca\u00c8\u0001\u0000\u0000\u0000"+
		"\u00ca\u00cb\u0001\u0000\u0000\u0000\u00cb\u001d\u0001\u0000\u0000\u0000"+
		"\u00cc\u00ce\u0005$\u0000\u0000\u00cd\u00cf\u00036\u001b\u0000\u00ce\u00cd"+
		"\u0001\u0000\u0000\u0000\u00ce\u00cf\u0001\u0000\u0000\u0000\u00cf\u00d0"+
		"\u0001\u0000\u0000\u0000\u00d0\u00d1\u0005%\u0000\u0000\u00d1\u001f\u0001"+
		"\u0000\u0000\u0000\u00d2\u00d9\u00036\u001b\u0000\u00d3\u00d5\u0005\""+
		"\u0000\u0000\u00d4\u00d6\u0003\"\u0011\u0000\u00d5\u00d4\u0001\u0000\u0000"+
		"\u0000\u00d5\u00d6\u0001\u0000\u0000\u0000\u00d6\u00d7\u0001\u0000\u0000"+
		"\u0000\u00d7\u00d9\u0005#\u0000\u0000\u00d8\u00d2\u0001\u0000\u0000\u0000"+
		"\u00d8\u00d3\u0001\u0000\u0000\u0000\u00d9!\u0001\u0000\u0000\u0000\u00da"+
		"\u00df\u0003 \u0010\u0000\u00db\u00dc\u0005\'\u0000\u0000\u00dc\u00de"+
		"\u0003 \u0010\u0000\u00dd\u00db\u0001\u0000\u0000\u0000\u00de\u00e1\u0001"+
		"\u0000\u0000\u0000\u00df\u00dd\u0001\u0000\u0000\u0000\u00df\u00e0\u0001"+
		"\u0000\u0000\u0000\u00e0#\u0001\u0000\u0000\u0000\u00e1\u00df\u0001\u0000"+
		"\u0000\u0000\u00e2\u00ed\u0005\u0003\u0000\u0000\u00e3\u00e8\u0003&\u0013"+
		"\u0000\u00e4\u00e5\u0005\'\u0000\u0000\u00e5\u00e7\u0003&\u0013\u0000"+
		"\u00e6\u00e4\u0001\u0000\u0000\u0000\u00e7\u00ea\u0001\u0000\u0000\u0000"+
		"\u00e8\u00e6\u0001\u0000\u0000\u0000\u00e8\u00e9\u0001\u0000\u0000\u0000"+
		"\u00e9\u00ed\u0001\u0000\u0000\u0000\u00ea\u00e8\u0001\u0000\u0000\u0000"+
		"\u00eb\u00ed\u0001\u0000\u0000\u0000\u00ec\u00e2\u0001\u0000\u0000\u0000"+
		"\u00ec\u00e3\u0001\u0000\u0000\u0000\u00ec\u00eb\u0001\u0000\u0000\u0000"+
		"\u00ed%\u0001\u0000\u0000\u0000\u00ee\u00f0\u0003L&\u0000\u00ef\u00f1"+
		"\u0005,\u0000\u0000\u00f0\u00ef\u0001\u0000\u0000\u0000\u00f0\u00f1\u0001"+
		"\u0000\u0000\u0000\u00f1\u00f3\u0001\u0000\u0000\u0000\u00f2\u00f4\u0003"+
		"\u001e\u000f\u0000\u00f3\u00f2\u0001\u0000\u0000\u0000\u00f3\u00f4\u0001"+
		"\u0000\u0000\u0000\u00f4\'\u0001\u0000\u0000\u0000\u00f5\u00f6\u0003*"+
		"\u0015\u0000\u00f6\u00f7\u0005\u001a\u0000\u0000\u00f7\u00f8\u00036\u001b"+
		"\u0000\u00f8)\u0001\u0000\u0000\u0000\u00f9\u00fd\u0005,\u0000\u0000\u00fa"+
		"\u00fc\u0003,\u0016\u0000\u00fb\u00fa\u0001\u0000\u0000\u0000\u00fc\u00ff"+
		"\u0001\u0000\u0000\u0000\u00fd\u00fb\u0001\u0000\u0000\u0000\u00fd\u00fe"+
		"\u0001\u0000\u0000\u0000\u00fe+\u0001\u0000\u0000\u0000\u00ff\u00fd\u0001"+
		"\u0000\u0000\u0000\u0100\u0101\u0005$\u0000\u0000\u0101\u0102\u00036\u001b"+
		"\u0000\u0102\u0103\u0005%\u0000\u0000\u0103-\u0001\u0000\u0000\u0000\u0104"+
		"\u0105\u00030\u0018\u0000\u0105\u0107\u0005 \u0000\u0000\u0106\u0108\u0003"+
		"2\u0019\u0000\u0107\u0106\u0001\u0000\u0000\u0000\u0107\u0108\u0001\u0000"+
		"\u0000\u0000\u0108\u0109\u0001\u0000\u0000\u0000\u0109\u010a\u0005!\u0000"+
		"\u0000\u010a/\u0001\u0000\u0000\u0000\u010b\u010c\u0007\u0001\u0000\u0000"+
		"\u010c1\u0001\u0000\u0000\u0000\u010d\u0112\u00036\u001b\u0000\u010e\u010f"+
		"\u0005\'\u0000\u0000\u010f\u0111\u00036\u001b\u0000\u0110\u010e\u0001"+
		"\u0000\u0000\u0000\u0111\u0114\u0001\u0000\u0000\u0000\u0112\u0110\u0001"+
		"\u0000\u0000\u0000\u0112\u0113\u0001\u0000\u0000\u0000\u01133\u0001\u0000"+
		"\u0000\u0000\u0114\u0112\u0001\u0000\u0000\u0000\u0115\u0116\u00036\u001b"+
		"\u0000\u01165\u0001\u0000\u0000\u0000\u0117\u0118\u00038\u001c\u0000\u0118"+
		"7\u0001\u0000\u0000\u0000\u0119\u011e\u0003:\u001d\u0000\u011a\u011b\u0005"+
		"\u0011\u0000\u0000\u011b\u011d\u0003:\u001d\u0000\u011c\u011a\u0001\u0000"+
		"\u0000\u0000\u011d\u0120\u0001\u0000\u0000\u0000\u011e\u011c\u0001\u0000"+
		"\u0000\u0000\u011e\u011f\u0001\u0000\u0000\u0000\u011f9\u0001\u0000\u0000"+
		"\u0000\u0120\u011e\u0001\u0000\u0000\u0000\u0121\u0126\u0003<\u001e\u0000"+
		"\u0122\u0123\u0005\u0012\u0000\u0000\u0123\u0125\u0003<\u001e\u0000\u0124"+
		"\u0122\u0001\u0000\u0000\u0000\u0125\u0128\u0001\u0000\u0000\u0000\u0126"+
		"\u0124\u0001\u0000\u0000\u0000\u0126\u0127\u0001\u0000\u0000\u0000\u0127"+
		";\u0001\u0000\u0000\u0000\u0128\u0126\u0001\u0000\u0000\u0000\u0129\u012e"+
		"\u0003>\u001f\u0000\u012a\u012b\u0007\u0002\u0000\u0000\u012b\u012d\u0003"+
		">\u001f\u0000\u012c\u012a\u0001\u0000\u0000\u0000\u012d\u0130\u0001\u0000"+
		"\u0000\u0000\u012e\u012c\u0001\u0000\u0000\u0000\u012e\u012f\u0001\u0000"+
		"\u0000\u0000\u012f=\u0001\u0000\u0000\u0000\u0130\u012e\u0001\u0000\u0000"+
		"\u0000\u0131\u0136\u0003@ \u0000\u0132\u0133\u0007\u0003\u0000\u0000\u0133"+
		"\u0135\u0003@ \u0000\u0134\u0132\u0001\u0000\u0000\u0000\u0135\u0138\u0001"+
		"\u0000\u0000\u0000\u0136\u0134\u0001\u0000\u0000\u0000\u0136\u0137\u0001"+
		"\u0000\u0000\u0000\u0137?\u0001\u0000\u0000\u0000\u0138\u0136\u0001\u0000"+
		"\u0000\u0000\u0139\u013e\u0003B!\u0000\u013a\u013b\u0007\u0004\u0000\u0000"+
		"\u013b\u013d\u0003B!\u0000\u013c\u013a\u0001\u0000\u0000\u0000\u013d\u0140"+
		"\u0001\u0000\u0000\u0000\u013e\u013c\u0001\u0000\u0000\u0000\u013e\u013f"+
		"\u0001\u0000\u0000\u0000\u013fA\u0001\u0000\u0000\u0000\u0140\u013e\u0001"+
		"\u0000\u0000\u0000\u0141\u0146\u0003D\"\u0000\u0142\u0143\u0007\u0005"+
		"\u0000\u0000\u0143\u0145\u0003D\"\u0000\u0144\u0142\u0001\u0000\u0000"+
		"\u0000\u0145\u0148\u0001\u0000\u0000\u0000\u0146\u0144\u0001\u0000\u0000"+
		"\u0000\u0146\u0147\u0001\u0000\u0000\u0000\u0147C\u0001\u0000\u0000\u0000"+
		"\u0148\u0146\u0001\u0000\u0000\u0000\u0149\u014a\u0005\u0013\u0000\u0000"+
		"\u014a\u014f\u0003D\"\u0000\u014b\u014c\u0005\u001c\u0000\u0000\u014c"+
		"\u014f\u0003D\"\u0000\u014d\u014f\u0003F#\u0000\u014e\u0149\u0001\u0000"+
		"\u0000\u0000\u014e\u014b\u0001\u0000\u0000\u0000\u014e\u014d\u0001\u0000"+
		"\u0000\u0000\u014fE\u0001\u0000\u0000\u0000\u0150\u0151\u0005 \u0000\u0000"+
		"\u0151\u0152\u0003N\'\u0000\u0152\u0153\u0005!\u0000\u0000\u0153\u0154"+
		"\u0003D\"\u0000\u0154\u0157\u0001\u0000\u0000\u0000\u0155\u0157\u0003"+
		"H$\u0000\u0156\u0150\u0001\u0000\u0000\u0000\u0156\u0155\u0001\u0000\u0000"+
		"\u0000\u0157G\u0001\u0000\u0000\u0000\u0158\u0160\u0003J%\u0000\u0159"+
		"\u0160\u0003*\u0015\u0000\u015a\u0160\u0003.\u0017\u0000\u015b\u015c\u0005"+
		" \u0000\u0000\u015c\u015d\u00036\u001b\u0000\u015d\u015e\u0005!\u0000"+
		"\u0000\u015e\u0160\u0001\u0000\u0000\u0000\u015f\u0158\u0001\u0000\u0000"+
		"\u0000\u015f\u0159\u0001\u0000\u0000\u0000\u015f\u015a\u0001\u0000\u0000"+
		"\u0000\u015f\u015b\u0001\u0000\u0000\u0000\u0160I\u0001\u0000\u0000\u0000"+
		"\u0161\u0162\u0007\u0006\u0000\u0000\u0162K\u0001\u0000\u0000\u0000\u0163"+
		"\u0164\u0003N\'\u0000\u0164M\u0001\u0000\u0000\u0000\u0165\u0166\u0007"+
		"\u0007\u0000\u0000\u0166O\u0001\u0000\u0000\u0000\"SY_z\u0090\u0099\u00a4"+
		"\u00a8\u00ac\u00b3\u00b9\u00c1\u00c6\u00ca\u00ce\u00d5\u00d8\u00df\u00e8"+
		"\u00ec\u00f0\u00f3\u00fd\u0107\u0112\u011e\u0126\u012e\u0136\u013e\u0146"+
		"\u014e\u0156\u015f";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}