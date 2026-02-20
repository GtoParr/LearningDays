package Sel;

import java.time.Duration;

import java.util.List;

import java.util.concurrent.TimeUnit;
import java.util.function.Function;
import java.util.function.IntFunction;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementNotInteractableException;
import org.openqa.selenium.Keys;

import org.openqa.selenium.WebDriver;

import org.openqa.selenium.WebElement;

import org.openqa.selenium.chrome.ChromeDriver;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

//import com.sun.org.apache.xpath.internal.functions.Function;

public class Dynamicallyleadedpage {
	

	public static void main(String[] args) throws InterruptedException {

		// pagina para test en una terminal:
		// https://rahulshettyacademy.com/dropdownsPractise/

		// Empezamos con los dropsdowns statics

		// Esto es para correr usando googlechrome

		System.setProperty("webdriver.chrome.driver", "C:/SeleniumDrivers/chromedriver.exe");
		WebDriver driver = new ChromeDriver();// Corre todo en google
		driver.navigate().to("https://the-internet.herokuapp.com/dynamic_loading/1"); // llama la pagina\
		
		
		
		driver.findElement(By.xpath("//button[contains(text(),'Start')]")).click();
		
		Wait<WebDriver> wait =
		        new FluentWait<>(driver)
		            .withTimeout(Duration.ofSeconds(500))
		            .pollingEvery(Duration.ofMillis(300))
		            .ignoring(ElementNotInteractableException.class);		   
		
	  WebElement foo = wait.until(new Function<WebDriver,WebElement>(){
		  
		  public WebElement apply(WebDriver driver) {
			  if (driver.findElement(By.cssSelector("div[id='finish']")).isDisplayed()) {
				 
				  return driver.findElement(By.cssSelector("div[id='finish']"));

			  }
			  else 
				  return null;
		  }
	  });
	 System.out.println( driver.findElement(By.cssSelector("div[id='finish']")).isDisplayed());
	 Thread.sleep(10000);
	 System.out.println( driver.findElement(By.cssSelector("div[id='finish']")).isDisplayed());

		
		
    	}
}
