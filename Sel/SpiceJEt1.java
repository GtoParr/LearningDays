package Sel;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SpiceJEt1 {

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

		driver.navigate().to("https://www.spicejet.com/"); // llama la pagina
		// Para manejar las ventajas
		driver.manage().window().maximize(); // maximisa la ventana

		// *************************************************Cuerpo del
		// programa************

		driver.findElement(By.xpath("//div[@data-testid='round-trip-radio-button']")).click();
		driver.findElement(By.xpath("//div[@data-testid='round-trip-radio-button']")).isSelected();

		// select From

		// driver.findElement(By.xpath("//div[@data-testid='to-testID-origin']")).click();

		driver.findElement(By.xpath("//div[@data-testid='to-testID-destination']")).click();
		driver.findElement(By.xpath("(//div[normalize-space()='Kempegowda International Airport'])[1]")).click();
		// driver.findElement(By.xpath("//div[@class='css-76zvg2 css-bfa6kz r-homxoj
		// r-ubezar']")).click();

		// Fecha
		driver.findElement(By.xpath("(//div[@data-focusable='true'])[51]")).click();// 28 de enero
		driver.findElement(By.xpath("(//div[@data-focusable='true'])[83]")).click();// febrero 21

		// Numero de pasajeros
		driver.findElement(By.xpath("//div[@data-testid='home-page-travellers']")).click();
		driver.findElement(By.xpath("//div[@data-testid='Adult-testID-plus-one-cta']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//div[@data-testid='Children-testID-plus-one-cta']")).click();
		driver.findElement(By.xpath("//div[@data-testid='Infant-testID-plus-one-cta']")).click();

		// Currency
		driver.findElement(By.xpath("//div[normalize-space()='Currency']")).click();
		driver.findElement(By.xpath("(//div[contains(text(),'EUR')])[1]")).click();

		// Tipo de pasajero
		driver.findElement(By.xpath("(//div[@class='css-1dbjc4n r-7o8qx1'])[2]")).click();

		// Search button
		driver.findElement(By.xpath("//div[@data-testid='home-page-flight-cta']")).click();

	}

}
