package Sel;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class cuantoslinkhay {
	
	public static void main(String[] args) throws InterruptedException {

		// pagina para test en una terminal:
		// https://rahulshettyacademy.com/dropdownsPractise/

		// Empezamos con los dropsdowns statics

		// Esto es para correr usando googlechrome

		System.setProperty("webdriver.chrome.driver", "C:/SeleniumDrivers/chromedriver.exe");
		WebDriver driver = new ChromeDriver();// Corre todo en google
		driver.navigate().to("https://rahulshettyacademy.com/AutomationPractice/"); // llama la pagina\
		Thread.sleep(2000);
		System.out.println( driver.findElements(By.tagName("a")).size());// cuenta la cantidad de tagnames con a
		
		// contar los links que estan en la parte de abajo nada mas
		
        WebElement footerdriver= driver.findElement(By.id("gf-BIG"));	// hace que solo lea la parte de abajo
		System.out.println( footerdriver.findElements(By.tagName("a")).size());// cuenta la cantidad de tagnames con a
		
		// Solo quiere la primera columa

        WebElement coloumdriver=footerdriver.findElement(By.xpath("//tbody/tr/td[1]/ul[1]"));
        System.out.println( coloumdriver.findElement(By.tagName("a")).getSize());//tbody/tr/td[1]/ul[1]
		// obten cada link
        
        
        driver.quit();
		
	}
}
