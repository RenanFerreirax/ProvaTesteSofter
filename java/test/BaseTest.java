package test;

import java.util.concurrent.TimeUnit;

import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BaseTest {
	
	protected static WebDriver driver;
	

	protected static final String DIRETORIO_BASE = "file:///C:/Users/36129382024.1m/Downloads/selenium-lab-clayton/selenium-lab-main/sistema/"; 
	

	protected static final String PATH_DRIVE = "src/test/resources/chromedriver1420744459.exe";

	@BeforeClass
	public static void iniciar() {
		System.setProperty("webdriver.chrome.driver", PATH_DRIVE);
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
	}
	
	@AfterClass
    public static void finalizar() {
	    if (driver != null) {
            driver.quit();
        }
    }
}