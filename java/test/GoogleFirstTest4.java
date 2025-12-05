package test;

import static org.junit.Assert.assertTrue;

import org.junit.BeforeClass;

//import java.util.concurrent.TimeUnit;

import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;

import pageObject.GooglePO;


public class GoogleFirstTest4  extends BaseTest{
	
	private static GooglePO googlePage;
	
	@BeforeClass
	public static void prepararTeste() {
		driver.get("https://www.duckduckgo.com");
		googlePage = new GooglePO(driver);
	}


	@Test
	public void pesquisarNoGoogle() {

//		WebElement inputPesquisa = driver.findElement(By.name("q"));
//		inputPesquisa.sendKeys("receita de bolo de cenoura" + Keys.ENTER);
		
		googlePage.inputPesquisa.sendKeys("receita de bolo de cenoura" + Keys.ENTER);
		
//		String resultado = driver.findElement(By.cssSelector("#react-layout article")).getText();
		String resultado = driver.findElement(By.cssSelector("#react-layout article")).getText();
		
		System.out.println("Texto encotrado:" + resultado);
		
		assertTrue(resultado.contains("cenoura"));
		
//		driver.quit();
	}
	
	
	@Test
	public void pesquisarNoGoogle2() {
	
//	googlePage.inputPesquisa.sendKeys("receita de bolo de cenoura" + Keys.ENTER);
		googlePage.pesquisa("receita de bolo de cenoura");
		
//	String resultado = driver.findElement(By.cssSelector("#react-layout article")).getText();
		String resultado = googlePage.obterResultadoDaPesquisa();
		
		System.out.println("Texto encotrado:" + resultado);
		
		assertTrue(resultado.contains("cenoura"));
		
	}

}
