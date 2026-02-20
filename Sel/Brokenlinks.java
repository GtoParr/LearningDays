package Sel;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URISyntaxException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class Brokenlinks {
	
	public static void main(String[] args) throws InterruptedException, IOException, URISyntaxException {

		

		System.setProperty("webdriver.chrome.driver", "C:/SeleniumDrivers/chromedriver.exe");
		WebDriver driver = new ChromeDriver();// Corre todo en google
		driver.navigate().to("https://rahulshettyacademy.com/AutomationPractice/"); // llama la pagina\
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		
		//driver.findElement(By.xpath("//a[@href='https://rahulshettyacademy.com/brokenlink']")).click();
		
		//Buscar cual link no funciona  Broken URL
		//driver.findElement(By.xpath("//a[@href='https://rahulshettyacademy.com/brokenlink']")).click();
		// JAva methods will call de URL's and get your status
		
		// Obtener todos los links
		// Si dan 404 quiere decir que no funcionan 
		
		//String url= driver.findElement(By.xpath("//a[@href='https://www.soapui.org/']")).getAttribute("href");
		String url= driver.findElement(By.xpath("//a[@href='https://rahulshettyacademy.com/brokenlink']")).getAttribute("href");

        HttpURLConnection conn =(HttpURLConnection)new java.net.URI(url).toURL().openConnection();		
        conn.setRequestMethod("HEAD");
        conn.connect();
       int reponse= conn.getResponseCode();
       System.out.println(reponse);

		
		
	}
}
