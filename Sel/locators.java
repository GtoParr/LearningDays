package Sel;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;             // se necesita para todo
import org.openqa.selenium.chrome.ChromeDriver;   // esto es importante para correr Chrome
//import org.openqa.selenium.firefox.FirefoxDriver; // esto es importante para correr FF
//import org.openqa.selenium.edge.EdgeDriver;       // esto es importante para que corra en edge

public class locators {
	
	public static void main(String[] args) throws InterruptedException {
		
		//*******************************************************************************************		
		
		 // Esto es para correr usando googlechrome
		 
		 System.setProperty("webdriver.chrome.driver", "C:/SeleniumDrivers/chromedriver.exe" );
		 WebDriver driver = new ChromeDriver();//Corre todo en google  
		 
		//*******************************************************************************************		
		  /*		
				//Esto es para correr usando Firefox
						System.setProperty("webdriver.gecko.driver", "C:/SeleniumDrivers/geckodriver.exe" );
						WebDriver driver = new FirefoxDriver(); 		*/

		//*******************************************************************************************		
				
		/*		// esto es para que corra en edge
				System.setProperty("webdriver.edge.driver","C:/SeleniumDrivers/msedgedriver.exe");
				WebDriver driver = new EdgeDriver();
		*/		
				
				
				
				//*****************************************************************************************************************
		// Llamma una pagina web y busca lo que esta en la pesta;a
		 
		/*		driver.get("https:rahulshettyacademy.com");
				driver.getTitle();
				System.out.println(driver.getTitle()); // imprime en la consola el titulod e la pagina, lo que esta en la pesta;a
				System.out.println(driver.getCurrentUrl());// Te dice que web esta cargando
				driver.close();//close the current window
				//driver.quit(); //Cierra todas las ventanas abiertas durante el test 
		*/
		 
		 //******************************************************************************************************
		 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));// cambiar el tiempo de espera a 5 segundos
		 driver.get("https://rahulshettyacademy.com/locatorspractice/"); // llama la pagina
		 driver.findElement(By.id("inputUsername")).sendKeys("zeusrodd.32"); // escribe un numero buscando por id
		 driver.findElement(By.name("inputPassword")).sendKeys("213287112"); // escibe buscando por name
		 driver.findElement(By.className("signInBtn")).click(); // busca por class y hace click
		 
		 System.out.println(driver.findElement(By.cssSelector("p.error")).getText());// busca un elemento usando css p.error $('p.error') en la consola
		 
		 //driver.close();
		 
		 // Seleccionamos forgot your password
		 
		 //driver.findElement(By.className("forgot-pwd-container")).click();
		 driver.findElement(By.linkText("Forgot your password?")).click();
		 //driver.close();
		 //By Xpad 
		 driver.findElement(By.xpath("//input[@placeholder='Name']")).sendKeys("RataMandril");  
		 //driver.findElement(By.xpath("//input[@placeholder='Email']")).sendKeys("RataMandril"); 
		 driver.findElement(By.cssSelector("input[placeholder='Email']")).sendKeys("RataMandril"); 
		 driver.findElement(By.xpath("//input[@type='text'][2]")).clear();// Borra el email buscandolo como index 2 desde un xpath $('input[type="text"]:nth-Child(2)')
		 //driver.findElement(By.cssSelector("input[placeholder='Email']")).clear(); 

		 driver.findElement(By.cssSelector("input[placeholder='Email']")).sendKeys("RataMandril2"); 

		 driver.findElement(By.xpath("//input[@placeholder='Phone Number']")).sendKeys("RataMandril");
		 driver.findElement(By.cssSelector("input[type='text']:nth-child(4)")).clear(); 
		 
		 Thread.sleep(1000); // espera 1 segundo
		 //driver.findElement(By.className("reset-pwd-btn")).click();
		 driver.findElement(By.cssSelector(".reset-pwd-btn")).click();

		 
         // //Tagname[@attribute='value'][index]
		 

		

		
	}
	

}
