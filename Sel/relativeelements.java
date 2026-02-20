package Sel;

import java.io.IOException;
import java.net.URISyntaxException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import static org.openqa.selenium.support.locators.RelativeLocator.*;

public class relativeelements {
	public static void main(String[] args) throws InterruptedException, IOException, URISyntaxException {

		//System.setProperty("webdriver.chrome.driver", "C:/SeleniumDrivers/chromedriver.exe");
		
		WebDriver driver = new ChromeDriver();// Corre todo en google
		driver.navigate().to("https://rahulshettyacademy.com/angularpractice/"); // llama la pagina\
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		
		WebElement nameEditbox =driver.findElement(By.cssSelector("[name='name']"));
		
		System.out.println( driver.findElement(with(By.tagName("label")).above(nameEditbox)).getText());
		
		
  }
}
