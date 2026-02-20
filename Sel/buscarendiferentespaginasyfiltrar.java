package Sel;

import java.io.IOException;
import java.net.URISyntaxException;
import java.util.List;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class buscarendiferentespaginasyfiltrar {
	public static void main(String[] args) throws InterruptedException, IOException, URISyntaxException {

		//System.setProperty("webdriver.chrome.driver", "C:/SeleniumDrivers/chromedriver.exe");
		
		WebDriver driver = new ChromeDriver();// Corre todo en google
		driver.navigate().to("https://rahulshettyacademy.com/seleniumPractise/#/offers"); // llama la pagina\
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		
		//CLick on column
		driver.findElement(By.xpath("//tr/th[1]")).click();
		//Capture all webelements in to list
		
		List <WebElement> ElementList= driver.findElements(By.xpath("//tr/td[1]"));
		//capture text of all webelements into new(new original) list
		List<String> originalList =ElementList.stream().map(s->s.getText()).collect(Collectors.toList()); //captura todo el texto y lo poene en S
		//sort in the original list of step 3 -> sorted list
		List<String>sortedlist= originalList.stream().sorted().collect(Collectors.toList());		
		//compare original vs sorted list
		//Assert.assertTrue(originalList.equals(sortedlist));
		
		// scan the name column with the get text -> Rice-> print the price of the rice
		String Veg = "Mango";
		List<Object> Price;
		do {
		List<WebElement> rows= driver.findElements(By.xpath("//tr/td[1]"));
		 Price= rows.stream().filter(s->s.getText().contains(Veg)).
		map(s->getPriceVeggie(s)).collect(Collectors.toList());
		
		Price.forEach(a->System.out.print("El precio del "+Veg+" es:"+a));
		
		if(Price.size()==0) {
			driver.findElement(By.xpath("//a[@aria-label='Next']")).click();
		    }
		}while(Price.size()==0);

		driver.quit();
	}

	private static Object getPriceVeggie(WebElement s) {
		
		String pricevalue= s.findElement(By.xpath("following-sibling::td[1]")).getText(); ////tr/td[1]/following-sibling::td[1] como la s ya tiene la mitad del xpad
		return pricevalue;                                                                // Solo ponemos la parte que llama al pariente 
	}

}
