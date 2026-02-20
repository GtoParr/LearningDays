package Sel;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class frames {
		public static void main(String[] args) throws InterruptedException {

			System.setProperty("webdriver.chrome.driver", "C:/SeleniumDrivers/chromedriver.exe");
			WebDriver driver = new ChromeDriver();// Corre todo en google
			driver.navigate().to("https://jqueryui.com/droppable/"); // llama la pagina\
			Thread.sleep(1000);
			
			driver.switchTo().frame(driver.findElement(By.cssSelector("iframe[class='demo-frame']")));// busca el marco q contiene las cosas
			//driver.findElement(By.id("draggable")).click();// ahora que ya es visible dentro del cuadro, puedo seleccionarlo
			Actions a = new Actions(driver);
			WebElement source = driver.findElement(By.id("draggable"));
			WebElement target = driver.findElement(By.id("droppable"));
			
			a.dragAndDrop(source, target).build().perform();
			
		}
}
