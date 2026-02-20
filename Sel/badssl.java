package Sel;

import java.lang.reflect.Proxy;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class badssl {

	
	public static void main(String[] args) throws InterruptedException {

	
        ChromeOptions option = new ChromeOptions(); // Habilita herramientas para chrome
        option.setAcceptInsecureCerts(true); // Pregunta si es segura la pagina
       // option.addExtensions(null) //con esto puedes llamar extenciones de 
       
        
       /* // asi se seta un proxy\
        Proxy proxy = new Proxy();
        proxy.setHttpProxy("ipadress:444444");
        option.getCapability("Proxy",value);
        */
        
        
		System.setProperty("webdriver.chrome.driver", "C:/SeleniumDrivers/chromedriver.exe");
		
		WebDriver driver = new ChromeDriver(option);// COn esta accion le dices que tienes opciones avanzadas de Chrome
		//WebDriver driver = new ChromeDriver();// Corre todo en google
		driver.navigate().to("https://expired.badssl.com/"); // llama la pagina\
		Thread.sleep(1000);
		
	   System.out.println(driver.getTitle());
		
  }
}
