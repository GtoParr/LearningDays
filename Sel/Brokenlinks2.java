package Sel;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URISyntaxException;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class Brokenlinks2 {

	

	public static void main(String[] args) throws InterruptedException, IOException, URISyntaxException {

		System.setProperty("webdriver.chrome.driver", "C:/SeleniumDrivers/chromedriver.exe");
		WebDriver driver = new ChromeDriver();// Corre todo en google
		driver.navigate().to("https://rahulshettyacademy.com/AutomationPractice/"); // llama la pagina\
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();

		List<WebElement> Links = driver.findElements(By.cssSelector("li[class$='gf-li'] a"));
		//List<WebElement> Links = driver.findElements(By.xpath("(//li[@class='gf-li']) [a]"));

       
		for (WebElement  link : Links) {

			String url = link.getAttribute("href");

			HttpURLConnection conn = (HttpURLConnection) new java.net.URI(url).toURL().openConnection();
			conn.setRequestMethod("HEAD");
			conn.connect();
			int reponse = conn.getResponseCode();
			System.out.println(reponse);
			
			if(reponse>400) {
			System.out.println("El link con el texto"+link.getText()+"Esta roto, con el codigo: " + reponse);
			}
		}

	}

}