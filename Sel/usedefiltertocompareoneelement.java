package Sel;

import java.io.IOException;
import java.net.URISyntaxException;
import java.util.List;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class usedefiltertocompareoneelement {
	
	public static void main(String[] args) throws InterruptedException, IOException, URISyntaxException {

		//System.setProperty("webdriver.chrome.driver", "C:/SeleniumDrivers/chromedriver.exe");
		
		WebDriver driver = new ChromeDriver();// Corre todo en google
		driver.navigate().to("https://rahulshettyacademy.com/seleniumPractise/#/offers"); // llama la pagina\
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		
		//CLick on column
		driver.findElement(By.id("search-field")).sendKeys("Rice");
		//Capture all webelements in to list
		
		List <WebElement> Vegetal= driver.findElements(By.xpath("//tr/td[1]"));
		
		List<WebElement> filterlist=Vegetal.stream().filter(veggie->veggie.getText().contains("Rice")).
				collect(Collectors.toList());
		
		Assert.assertEquals(Vegetal.size(), filterlist.size());
	}
}
