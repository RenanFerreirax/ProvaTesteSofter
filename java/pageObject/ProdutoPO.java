package pageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions; 
import org.openqa.selenium.support.ui.WebDriverWait;

public class ProdutoPO extends BasePO {


    private By btnAdicionar = By.id("btn-adicionar"); 
    private By inputNome = By.id("nome");
    private By inputValor = By.id("valor"); 
    private By inputQuantidade = By.id("quantidade");
    private By btnSalvar = By.id("btn-salvar");
    private By divMensagem = By.id("mensagem"); 

    public ProdutoPO(WebDriver driver) {
        super(driver);
    }

    public void abrirModalCadastro() {
        driver.findElement(btnAdicionar).click();
        driver.findElement(btnAdicionar).click();
    }
    
    public void escreverNome(String nome) {
        driver.findElement(inputNome).clear();
        driver.findElement(inputNome).sendKeys(nome);
    }

    public void escreverValor(String valor) { 
        driver.findElement(inputValor).clear();
        driver.findElement(inputValor).sendKeys(valor);
    }

    public void escreverQuantidade(String quantidade) {
        driver.findElement(inputQuantidade).clear();
        driver.findElement(inputQuantidade).sendKeys(quantidade);
    }

    public void clicarSalvar() {
        driver.findElement(btnSalvar).click();
    }


    public void preencherEcadastrar(String nome, String valor, String quantidade) {
        escreverNome(nome);
        escreverValor(valor);
        escreverQuantidade(quantidade);
        clicarSalvar();
    }
    

    public String obterMensagem() {

        WebDriverWait wait = new WebDriverWait(driver, 5); 
        wait.until(ExpectedConditions.visibilityOfElementLocated(divMensagem));
        return driver.findElement(divMensagem).getText();
    }
}