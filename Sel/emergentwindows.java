package Sel;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class emergentwindows {
	public static void main(String[] args) throws InterruptedException {

		

		System.setProperty("webdriver.chrome.driver", "C:/SeleniumDrivers/chromedriver.exe");
		WebDriver driver = new ChromeDriver();// Corre todo en google
		driver.navigate().to("https://rahulshettyacademy.com/loginpagePractise/"); // llama la pagina\
		Thread.sleep(3000);
		// Buscar un modulo y posicionar el mouse sobre el objeto
		
	   driver.findElement(By.xpath("//a[@href='https://rahulshettyacademy.com/documents-request']")).click();
	   
	   Set <String> windows = driver.getWindowHandles();// Obtiene las ventanas y las pone en memorias
	   Iterator <String> it = windows.iterator(); //esto hace q las memorias puedan ser llamadas en order
	   String parentId =it.next();  // pirmer next primera ventana
	   String childId = it.next();  // segundo next la ventana emergente
	   
	   driver.switchTo().window(childId); // esto hace que ya vayas a la ventana q quieres, en este caso la segunda
	   String email2 = driver.findElement(By.cssSelector("a[href='mailto:mentor@rahulshettyacademy.com']")).getText();
	   
       // ejercicio de partir un parrafo para obtener  solo el email
	   
	    String emailid = driver.findElement(By.xpath("//p[@class='im-para red']")).getText().split("at")[1].split(" ")[1];
	    System.out.println(emailid);
	    // Nos regresamos a la ventana principal
       driver.switchTo().window(parentId);
	   driver.findElement(By.xpath("//input[@id='username']")).sendKeys(emailid);
 }     
}