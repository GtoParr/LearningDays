package Sel;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class revisarelmodulo {
public static void main(String[] args) throws InterruptedException {
		
		//*******************************************************************************************		
		
		 // Esto es para correr usando googlechrome
		 
		//System.setProperty("webdriver.chrome.driver", "C:/SeleniumDrivers/chromedriver.exe" );
		 WebDriver driver = new ChromeDriver();//Corre todo en google  
		 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));// cambiar el tiempo de espera a 5 segundos

		 
		 //******************************************************************************************************
		 driver.get("https://rahulshettyacademy.com/locatorspractice/"); // llama la pagina
		 driver.findElement(By.linkText("Forgot your password?")).click();
		 Thread.sleep(2000);

		 driver.findElement(By.cssSelector(".reset-pwd-btn")).click();
		 Thread.sleep(2000);
         String passWordText = driver.findElement(By.xpath("//p[@class='infoMsg']")).getText();
		 String[] passWordArray = passWordText.split("'");
		 ////String passWordArray2 = passWordArray[1].split("'")[0];
		 String password = passWordArray[1].split("'")[0];
		 System.out.println(password);
		 
	}

}
