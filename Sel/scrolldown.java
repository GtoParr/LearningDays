package Sel;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.idealized.Javascript;
import org.testng.Assert;

public class scrolldown {
	
	public static void main(String[] args) throws InterruptedException {

		// pagina para test en una terminal:
		// https://rahulshettyacademy.com/dropdownsPractise/

		// Empezamos con los dropsdowns statics

		// Esto es para correr usando googlechrome

		System.setProperty("webdriver.chrome.driver", "C:/SeleniumDrivers/chromedriver.exe");
		WebDriver driver = new ChromeDriver();// Corre todo en google
		driver.navigate().to("https://rahulshettyacademy.com/AutomationPractice/"); // llama la pagina\
		Thread.sleep(2000);
		
		//how to auto scroll en selenium aparentemente solo se puede hacer en js
		
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(0,500)");
		
		// por ejemplo buscar una talba y hacerle scroll
		// es necesario buscar la tabla y luego hacerle scrool
		
		Thread.sleep(3000);
		js.executeScript("document.querySelector('.tableFixHead').scrollTop=5000");
		
		// Para capturar los datos contenidos en la tabla
		
		//Primero ponemos todo en una lista
		
		List <WebElement>values= driver.findElements(By.cssSelector(".tableFixHead td:nth-child(4)"));// LA S siempre ten encuenta q son muchos elementos
		
		int sum =0;
		for (int i=0; i <values.size();i++) {
			 sum = sum + Integer.parseInt(values.get(i).getText());
			
			
					}
		
		int Total = Integer.parseInt( driver.findElement(By.cssSelector(".totalAmount")).getText().split(":")[1].trim());
		
		Assert.assertEquals(sum, Total); 
		
		driver.findElement(null).sendKeys(Keys.DOWN)
	}
}
