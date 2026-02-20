package Sel;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import java.nio.file.Files; // Alternativa moderna a FileUtils
import java.nio.file.StandardCopyOption;
public class miscelleanoues {

	public static void main(String[] args) throws InterruptedException, IOException {

	

		System.setProperty("webdriver.chrome.driver", "C:/SeleniumDrivers/chromedriver.exe");
		WebDriver driver = new ChromeDriver();// Corre todo en google
		driver.navigate().to("https://rahulshettyacademy.com/AutomationPractice/"); // llama la pagina\
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		Thread.sleep(1000);
	  
		
		/*File src= ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
	    File desdFile = new File("screenshot.png"); 
	    Files.copy(src.toPath() ,"C:\\Users\\zeusr\\Documents\\Selenium\\eclipse-java-2025-12-R-win32-x86_64 (1)\\eclipse");*/
		File srcFile = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		File destFile = new File("screenshot.png");
		Files.copy(srcFile.toPath(), destFile.toPath(), StandardCopyOption.REPLACE_EXISTING);

  }
}
