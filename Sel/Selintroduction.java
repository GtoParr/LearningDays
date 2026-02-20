package Sel;

import org.openqa.selenium.WebDriver;             // se necesita para todo
import org.openqa.selenium.chrome.ChromeDriver;   // esto es importante para correr Chrome
import org.openqa.selenium.firefox.FirefoxDriver; // esto es importante para correr FF
import org.openqa.selenium.edge.EdgeDriver;       // esto es importante para que corra en edge
class Selintroduction {

	public static void main(String[] args) {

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
// esto es el cuerpo del programa				
 
		driver.get("https:rahulshettyacademy.com");
		driver.getTitle();
		System.out.println(driver.getTitle()); // imprime en la consola el titulod e la pagina, lo que esta en la pesta;a
		System.out.println(driver.getCurrentUrl());// Te dice que web esta cargando
		driver.close();//close the current window
		//driver.quit(); //Cierra todas las ventanas abiertas durante el test 
	
		
		
		
	}
	
	
	
}
