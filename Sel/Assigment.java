package Sel;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class Assigment {
	public static void main(String[] args) throws InterruptedException{
		
		
		// pagina para test en una terminal: https://rahulshettyacademy.com/dropdownsPractise/
		
		// Empezamos con los dropsdowns statics
		

		 // Esto es para correr usando googlechrome
		 
		System.setProperty("webdriver.chrome.driver", "C:/SeleniumDrivers/chromedriver.exe" );
		 WebDriver driver = new ChromeDriver();//Corre todo en google  
		    //*****************************************************************************************************************
		 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));// cambiar el tiempo de espera a 5 segundos
				 //******************************************************************************************************
		
		 //*****************************************************************************************************************
		 
		 driver.navigate().to("https://rahulshettyacademy.com/angularpractice/"); // llama la pagina
		 //Para manejar las ventajas
		 driver.manage().window().maximize(); //maximisa la ventana
		 
		 // Set the name , password and emil
		 driver.findElement(By.xpath("//input[@name = 'name'][1]")).sendKeys("Carlos Monsibaes");
		 driver.findElement(By.xpath("//input[@name='email']")).sendKeys("carlomonzy@yopmail.com");
		 driver.findElement(By.id("exampleInputPassword1")).sendKeys("213287112");
		 
		 //Select I love ice cream
		 
		 driver.findElement(By.id("exampleCheck1")).click();
		 Assert.assertTrue( driver.findElement(By.id("exampleCheck1")).isSelected());
		 
		 // hacer click en genero 
		 
		 driver.findElement(By.id("exampleFormControlSelect1")).click();
		 driver.findElement(By.xpath("//option[normalize-space()='Female']")).click();
		 Thread.sleep(2000);
		 
		 //Select Student
		 driver.findElement(By.id("inlineRadio1")).click();
		 Assert.assertTrue( driver.findElement(By.id("inlineRadio1")).isSelected());
		 
		 //Date
		 
		 driver.findElement(By.xpath("//input[@type='date']")).sendKeys("1/19/2026");
		 
		 
		 //hacer click en submit
		 
		 driver.findElement(By.xpath("//input[@value='Submit']")).click();
		 driver.findElement(By.xpath("//a[@data-dismiss='alert'] ")).isDisplayed();
		 
		 driver.quit();
		
		 
	}
		 
}
