package Sel;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class assignmentswtichwindow {
	public static void main(String[] args) throws InterruptedException {

		System.setProperty("webdriver.chrome.driver", "C:/SeleniumDrivers/chromedriver.exe");
		WebDriver driver = new ChromeDriver();// Corre todo en google
		driver.navigate().to("https://the-internet.herokuapp.com/"); // llama la pagina\
		Thread.sleep(3000);

		// Seleccionamos el click here
		driver.findElement(By.cssSelector("a[href$='/windows']")).click();
		driver.findElement(By.xpath("//a[@href='/windows/new']")).click();

		Set<String> windows = driver.getWindowHandles();// Obtiene las ventanas y las pone en memorias
		Iterator<String> it = windows.iterator(); // esto hace q las memorias puedan ser llamadas en order
		String parentId = it.next(); // pirmer next primera ventana
		String childId = it.next(); // segundo next la ventana emergente

		driver.switchTo().window(childId);
		System.out.println(driver.findElement(By.xpath("//h3[text()='New Window']")).getText());
		driver.switchTo().window(parentId);
		System.out.println(driver.findElement(By.xpath("//h3[text()='Opening a new window']")).getText());

	}
}
