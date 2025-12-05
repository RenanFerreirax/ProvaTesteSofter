package test;

import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import pageObject.ProdutoPO;

public class ProdutoTest extends BaseTest {

    private ProdutoPO produtoPO; 
    
    // MENSAGEM DE ERRO EXATA: USANDO O TEXTO QUE VOCÊ CONFIRMOU
    private static final String MENSAGEM_ERRO_OBRIGATORIOS = "Todos os campos são obrigatórios para o cadastro!";

    @Before 
    public void setUp() {
        driver.get(DIRETORIO_BASE + "produtos.html"); 
        produtoPO = new ProdutoPO(driver);
    }

    // --- Casos de Teste Finais (JUnit 4) ---

    // TC002: Não deve cadastrar produto sem Nome
    @Test
    public void TC002_naoDeveCadastrarProdutoSemNome() {
        produtoPO.abrirModalCadastro();
        // Ação: Tenta cadastrar com nome vazio
        produtoPO.preencherEcadastrar("", "100.00", "5"); 

        String mensagemObtida = produtoPO.obterMensagem();
        
        // CORREÇÃO: Asserção de igualdade EXATA
        Assert.assertEquals("TC002 Falhou: A mensagem de erro esperada não foi exibida.", 
                            MENSAGEM_ERRO_OBRIGATORIOS, mensagemObtida);
    }

    // TC003: Não deve cadastrar produto com Valor inválido (Ex: Negativo)
    @Test
    public void TC003_naoDeveCadastrarProdutoComValorInvalido() {
        produtoPO.abrirModalCadastro();
        // Ação: Tenta cadastrar com valor inválido
        produtoPO.preencherEcadastrar("Mouse Pad", "-5", "1"); 

        String mensagemObtida = produtoPO.obterMensagem();
        
        // CORREÇÃO: Asserção de igualdade EXATA
        Assert.assertEquals("TC003 Falhou: A mensagem de erro esperada não foi exibida.", 
                            MENSAGEM_ERRO_OBRIGATORIOS, mensagemObtida);
    }
}