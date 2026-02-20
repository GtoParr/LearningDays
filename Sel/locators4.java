package Sel;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class locators4 {
	public static void main(String[] args) throws InterruptedException{
		
		
		 // Esto es para correr usando googlechrome
		 
		System.setProperty("webdriver.chrome.driver", "C:/SeleniumDrivers/chromedriver.exe" );
		 WebDriver driver = new ChromeDriver();//Corre todo en google  
		    //*****************************************************************************************************************
				 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));// cambiar el tiempo de espera a 5 segundos
				 //******************************************************************************************************
		
		 //*****************************************************************************************************************
		 //Para manejar las ventajas
		 driver.manage().window().maximize(); //maximisa la ventana
		 driver.get("https://google.com");
		 driver.navigate().to("https://rahulshettyacademy.com/AutomationPractice/"); // llama la pagina
		 driver.navigate().back();
		 driver.navigate().forward();

     
		//ejemplo de como apuntar a un hijo desde los padres ex:  //header/div/button[1]/parent::div/button[1]
         Thread.sleep(3000);
		 System.out.println( driver.findElement(By.xpath("//header/div/button[1]/parent::div/button[2]")).getText());
		 System.out.println( driver.findElement(By.xpath("//header/div/button[1]/parent::div/button[1]")).getText());
		 System.out.println( driver.findElement(By.xpath("//header/div/button[1]/parent::div/button[3]")).getText());
		 driver.close();

		 
		
	}
	
	
 
}
