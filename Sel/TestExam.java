package Sel;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class TestExam {
	
	public static void main(String[] args) throws InterruptedException {

	

		System.setProperty("webdriver.chrome.driver", "C:/SeleniumDrivers/chromedriver.exe");
		WebDriver driver = new ChromeDriver();// Corre todo en google
		driver.navigate().to("https://www.amazon.com.mx"); // llama la pagina\
		Thread.sleep(3000);
		// Buscar un modulo y posicionar el mouse sobre el objeto
		
		
		Actions a= new Actions(driver);
        // las acciones no se ejecutan si no das build perform
		
		WebElement move = driver.findElement(By.xpath("//div[@id='nav-link-accountList']"));
			//driver.findElement(By.xpath("//input[@id='twotabsearchtextbox']")).click();
	    
		

		a.moveToElement( driver.findElement(By.xpath("//input[@id='twotabsearchtextbox']"))).click().keyDown(Keys.SHIFT).sendKeys("llave de tuercas").doubleClick().build().perform();
		a.moveToElement(move).contextClick().build().perform();
		
		//a.moveToElement( driver.findElement(By.xpath("//input[@id='nav-search-submit-button']"))).contextClick().doubleClick().build().perform();

	}
}
