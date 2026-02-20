package Sel;

import java.time.Duration;
import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.openqa.selenium.support.ui.ExpectedConditions;
public class GreenKartMArket {

	public static void main(String[] args) throws InterruptedException {

		// pagina para test en una terminal:
		// https://rahulshettyacademy.com/dropdownsPractise/

		// Empezamos con los dropsdowns statics

		// Esto es para correr usando googlechrome

		System.setProperty("webdriver.chrome.driver", "C:/SeleniumDrivers/chromedriver.exe");
		WebDriver driver = new ChromeDriver();// Corre todo en google
		driver.navigate().to("https://rahulshettyacademy.com/seleniumPractise/#/"); // llama la pagina

		// *****************************************************************************************************************
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));// cambiar el tiempo de espera a 5 segundos
		// *****************************

		// Como obtener solo los articulos en una lista

		List <WebElement> verduras = driver.findElements(By.xpath("//h4[@class='product-name']"));
		//List <WebElement> Comprar = driver.findElements(By.xpath("//button[@text()='ADD TO CART']"));

		
		// Selecciona solo productos en la lista
		int Todos = verduras.size()-1;
		//String compra = verduras.get(28).getText();// de esta forma extraes los nombres just como los ve la plataforma
		  String[] compra = {"Tomato","Beans","Pista","Walnuts"};
		  //String[] compra = {"Cucumber","Brocolli","Beetroot"};

		  int j =0;
		for (int i =0;i <= Todos ;i++) {
			 
			 String[] name=verduras.get(i).getText().split("-");
			 String formatname = name[0].trim();
			
		     
			 if (formatname.contains(compra[j])) {
		     int iv= i+1;
			 driver.findElement(By.xpath("(//a[@class = 'increment'])["+iv+"]")).click();
			 System.out.println(formatname);
			 int btn= i+2;
			 driver.findElement(By.xpath("(//button[@type='button'])["+btn+"]")).click();
			 //Thread.sleep(3000);
			 j++;
			 if (j==compra.length) {
				 break;
			 }
			
			 
			 
			 
			 }
		}
		
		//**********************************************************************************************
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		 //hacemos click en la bosita

	 driver.findElement(By.cssSelector("img[alt$='Cart']")).click();
	 driver.findElement(By.xpath("(//button[@type='button'])[1]")).click();
	 driver.findElement(By.xpath("//input[@placeholder='Enter promo code']")).sendKeys("raulshettyacademy");
	 driver.findElement(By.cssSelector("button[class='promoBtn']")).click();
	 
	 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	 //Thread.sleep(5000);
	 //Invalid code ..!

	 System.out.println( driver.findElement(By.xpath("//span[@class='promoInfo']")).getText());
	 
	 driver.findElement(By.xpath("//input[@placeholder='Enter promo code']")).clear();
	 Assert.assertEquals(driver.findElement(By.xpath("//span[@class='promoInfo']")).getText(), "Invalid code ..!");

       	 
	 
	// Re escribir el codigo de descuento
	 driver.findElement(By.xpath("//input[@placeholder='Enter promo code']")).sendKeys("rahulshettyacademy");
	 driver.findElement(By.cssSelector("button[class='promoBtn']")).click();
	 //driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS)
	 Thread.sleep(5000);
	// driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
   wait.until()
	 
	 //Code applied ..!



	 System.out.println( driver.findElement(By.xpath("//span[@class='promoInfo']")).getText());

	 Assert.assertEquals(driver.findElement(By.xpath("//span[@class='promoInfo']")).getText(),"Code applied ..!");
	 
	  // Estos dos son para agregar 2 kilos de todo, es decir incrementar en 1 //
	 // llenar carrito de compara
		

	 /* 
	  for (int g =1;g <= Todos+1 ;g++) {
	  driver.findElement(By.xpath("(//a[@class = 'increment'])["+g+"]")).click();
	  int btn= g+1;
	  driver.findElement(By.xpath("(//button[@type='button'])["+btn+"]")).click();
	  }
	  */
	  /*List<WebElement> elementos =
	 * driver.findElements(By.xpath("//a[@class = 'increment']"));// captura los
	 * elementos // iguales
	 * 
	 * for (WebElement elemento : elementos) { elemento.click(); }
	 */
     driver.quit();
		
}
	}
