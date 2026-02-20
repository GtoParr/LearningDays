package Sel;

import java.io.IOException;
import java.net.URISyntaxException;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class multiplewindows {
	public static void main(String[] args) throws InterruptedException, IOException, URISyntaxException {

		WebDriver driver = new ChromeDriver();// Corre todo en google
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		
		
		driver.get("https://rahulshettyacademy.com/angularpractice/");
		//driver.switchTo().newWindow(WindowType.TAB);
		driver.switchTo().newWindow(WindowType.WINDOW);

		Set <String> ventanas=driver.getWindowHandles();
		Iterator<String> it=ventanas.iterator();
		String pretWindow=it.next();
		String childwindow=it.next();
		driver.switchTo().window(childwindow);// va ala ventaja hija
		driver.get("https://rahulshettyacademy.com/#/index");
		Thread.sleep(1000);
		String Cousename=driver.findElements(By.xpath("//div/h3")).get(6).getText();;
		
			
		
		driver.switchTo().window(pretWindow);//regresa a la ventana original
		
		driver.findElement(By.cssSelector("[name='name'")).sendKeys(Cousename);
		Thread.sleep(2000);
		driver.quit();
		

	}
}
