package Sel;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.asserts.*;

public class Dinamicdropdown {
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

		driver.navigate().to("https://rahulshettyacademy.com/dropdownsPractise/"); // llama la pagina
		// Para manejar las ventajas
		driver.manage().window().maximize(); // maximisa la ventana

		// *************************************************Cuerpo del
		// programa************

		// Seleccionar Tipo de viaje
		// Revisa que solo el boton one way este seleccionado
		driver.findElement(By.id("ctl00_mainContent_rbtnl_Trip_0")).click();
		System.out.println(driver.findElement(By.id("ctl00_mainContent_rbtnl_Trip_0")).isSelected());
		Assert.assertTrue(driver.findElement(By.id("ctl00_mainContent_rbtnl_Trip_0")).isSelected()); // Verifica el
																										// valor que sea
																										// verdadero
		System.out.println(driver.findElement(By.id("ctl00_mainContent_rbtnl_Trip_1")).isSelected());
		Assert.assertFalse(driver.findElement(By.id("ctl00_mainContent_rbtnl_Trip_1")).isSelected());
		System.out.println(driver.findElement(By.id("ctl00_mainContent_rbtnl_Trip_2")).isSelected());
		Assert.assertFalse(driver.findElement(By.id("ctl00_mainContent_rbtnl_Trip_2")).isSelected());

		// Seleccionar salida y destino

		driver.findElement(By.id("ctl00_mainContent_ddl_originStation1_CTXT")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//a[@value='BLR']")).click();

		Thread.sleep(2000);
		driver.findElement(By.id("ctl00_mainContent_ddl_destinationStation1_CTXT")).click();
		driver.findElement(By.xpath("(//a[@value='HYD'])[2]")).click();

		/*
		 * Hay que tener cuidado cuando los dropdowns son dependientes, puede haver dos
		 * con el mismo xpad <a href="#" class="" tooltip=""
		 * onclick="javascript:$CityDropDown.SetSelectedValue(this);return false;"
		 * text="Hyderabad (HYD)" value="HYD" style="" xpath="1"></a> <a href="#"
		 * class="" tooltip=""
		 * onclick="javascript:$CityDropDown.SetSelectedValue(this);return false;"
		 * text="Hyderabad (HYD)" value="HYD" style="" xpath="2"></a> para identificar
		 * el segundo xpad se utiliza ()[2] ejemplo //a[@value='BLR'] y
		 * "(//a[@value='HYD'])[2]"
		 * 
		 */

		// Encontrar los elementos que se activan cuando escribes algo en un dropdown

		driver.findElement(By.id("autosuggest")).sendKeys("ind");// ElementS para que encuentre todo
		Thread.sleep(2000);

		List<WebElement> options = driver.findElements(By.cssSelector("li[class$='ui-menu-item'] a"));// el espacio en
																										// css espara
																										// llamar a los
																										// child

		for (WebElement option : options) {

			if (option.getText().equalsIgnoreCase("India")) { // IgnoreCases quiere decir que solo si es completamente
																// igual
				option.click();
			}
		}

		// contar los checkboxes
		driver.findElements(By.cssSelector("input[type='checkbox']"));
		System.out.println(driver.findElements(By.cssSelector("input[type='checkbox']")).size());

		// Check boxes
		// Thread.sleep(2000);
		// driver.close();
	}
}
