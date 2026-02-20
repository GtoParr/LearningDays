package Sel;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Alert {

	public static void main(String[] args) throws InterruptedException {

		// pagina para test en una terminal:
		// https://rahulshettyacademy.com/dropdownsPractise/

		// Empezamos con los dropsdowns statics

		// Esto es para correr usando googlechrome

		System.setProperty("webdriver.chrome.driver", "C:/SeleniumDrivers/chromedriver.exe");
		WebDriver driver = new ChromeDriver();// Corre todo en google
		// *****************************************************************************************************************
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));// cambiar el tiempo de espera a 5 segundos
		// ******************************************************************************************************

		// *****************************************************************************************************************

		String text = "Gilberto Parra";
		driver.navigate().to("https://rahulshettyacademy.com/AutomationPractice/"); // llama la pagina
		// Para manejar las ventajas

		// Activar la alerta
		driver.findElement(By.id("name")).sendKeys(text);
		driver.findElement(By.id("alertbtn")).click();

		// las alertas normalmente no se puede anlizar, se utiliza
		System.out.println(driver.switchTo().alert().getText());

		Thread.sleep(2000);
		driver.switchTo().alert().accept();

		// Confirmar o negar algo
		// accept
		driver.findElement(By.id("name")).sendKeys(text);
		driver.findElement(By.cssSelector("[value$='Confirm']")).click();
		System.out.println(driver.switchTo().alert().getText());
		Thread.sleep(2000);
		driver.switchTo().alert().accept();

		// Cancel = dismiss
		driver.findElement(By.id("name")).sendKeys(text);
		driver.findElement(By.cssSelector("[value$='Confirm']")).click();
		System.out.println(driver.switchTo().alert().getText());
		Thread.sleep(2000);
		driver.switchTo().alert().dismiss();

	}
}
