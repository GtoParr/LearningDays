package Sel;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class assigment12 {
	
	public static void main(String[] args) throws InterruptedException {

		// pagina para test en una terminal:
		// https://rahulshettyacademy.com/dropdownsPractise/

		// Empezamos con los dropsdowns statics

		// Esto es para correr usando googlechrome

		System.setProperty("webdriver.chrome.driver", "C:/SeleniumDrivers/chromedriver.exe");
		WebDriver driver = new ChromeDriver();// Corre todo en google
		driver.navigate().to("https://rahulshettyacademy.com/AutomationPractice/"); // llama la pagina\
		Thread.sleep(1000);
		
		int row =  driver.findElements(By.cssSelector(".table-display tr")).size();
		
		
		
		int colums = driver.findElements(By.cssSelector("body > div:nth-child(6) > div:nth-child(1) > fieldset:nth-child(1) > table:nth-child(2) > tbody:nth-child(1) > tr:nth-child(4) > td")).size();
	    System.out.println(row +"x"+ colums);	
	    
	    
	    String Instr = driver.findElement(By.xpath("//body[1]/div[3]/div[1]/fieldset[1]/table[1]/tbody[1]/tr[3]/td[1]")).getText();
	    String Course = driver.findElement(By.xpath("//body[1]/div[3]/div[1]/fieldset[1]/table[1]/tbody[1]/tr[3]/td[2]")).getText();
	    String Prince = driver.findElement(By.xpath("//body[1]/div[3]/div[1]/fieldset[1]/table[1]/tbody[1]/tr[3]/td[3]")).getText();
	    System.out.println(Instr +","+ Course+","+Prince);	

	}

}
