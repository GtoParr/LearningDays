package Sel;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class locator3 {
	
	public static void main(String[] args) throws InterruptedException {
		
		//*******************************************************************************************		
		
		 // Esto es para correr usando googlechrome
		 
		System.setProperty("webdriver.chrome.driver", "C:/SeleniumDrivers/chromedriver.exe" );
		 WebDriver driver = new ChromeDriver();//Corre todo en google  
		 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));// cambiar el tiempo de espera a 5 segundos

		 
		 //******************************************************************************************************
		 
		 
		 String name = " rahul";
		 String password = getPassword(driver);
		 driver.get("https://rahulshettyacademy.com/locatorspractice/"); // llama la pagina
		 driver.findElement(By.id("inputUsername")).sendKeys(name); // escribe un numero buscando por id
		 driver.findElement(By.name("inputPassword")).sendKeys(password); // escibe buscando por name
		 driver.findElement(By.className("signInBtn")).click(); // busca por class y hace click
		 
		 Thread.sleep(2000);
		 System.out.println(driver.findElement(By.tagName("p")).getText());// busca un elemento busgando el tag name, ejemplo un parrafo
		 Assert.assertEquals(driver.findElement(By.tagName("p")).getText(),"You are successfully logged in.");// busca solo con la p de parrafo
		 Assert.assertEquals(driver.findElement(By.xpath("//h2[normalize-space()='Hello rahul,']")).getText(),"Hello"+name+","); // puedes concatener variables y strings
		 System.out.println(driver.findElement(By.xpath("//h2[normalize-space()='Hello rahul,']")).getText());
		 // Log out
		 driver.findElement(By.className("logout-btn")).click();
		 Thread.sleep(2000);

		 System.out.println(driver.findElement(By.xpath("//p[contains(text(),'An Academy to Learn Earn & Shine')]")).getText());// busca un elemento busgando el tag name, ejemplo un parrafo
		 Assert.assertEquals(driver.findElement(By.xpath("//p[contains(text(),'An Academy to Learn Earn & Shine')]")).getText(),"An Academy to Learn Earn & Shine in your QA Career");
		 Thread.sleep(1000);
		 driver.close();
		 
	}
	
	
	public static String getPassword(WebDriver driver) throws InterruptedException{

		 driver.get("https://rahulshettyacademy.com/locatorspractice/"); 
		driver.findElement(By.linkText("Forgot your password?")).click();
		 Thread.sleep(2000);

		 driver.findElement(By.cssSelector(".reset-pwd-btn")).click();
		 Thread.sleep(2000);
         String passWordText = driver.findElement(By.xpath("//p[@class='infoMsg']")).getText();
		 String[] passWordArray = passWordText.split("'");
		 //String passWordArray2 = passWordArray[1].split("'")[0];
		 String password = passWordArray[1].split("'")[0];
		 return password;

		
		
	}
	
	

}
