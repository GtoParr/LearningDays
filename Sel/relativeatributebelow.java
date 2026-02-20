package Sel;

import static org.openqa.selenium.support.locators.RelativeLocator.with;

import java.io.IOException;
import java.net.URISyntaxException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class relativeatributebelow {
	public static void main(String[] args) throws InterruptedException, IOException, URISyntaxException {

		WebDriver driver = new ChromeDriver();// Corre todo en google
		driver.navigate().to("https://rahulshettyacademy.com/angularpractice/"); // llama la pagina\
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();

		WebElement nameEditbox = driver.findElement(By.cssSelector("[name='name']"));

		System.out.println(driver.findElement(with(By.tagName("label")).above(nameEditbox)).getText());

		WebElement dateBirth = driver.findElement(By.cssSelector("label[for='dateofBirth']"));
		driver.findElement(with(By.tagName("input")).below(dateBirth)).click();

		WebElement icrecream = driver.findElement(By.xpath("//label[.='Check me out if you Love IceCreams!']"));
		driver.findElement(with(By.tagName("input")).toLeftOf(icrecream)).click();

		WebElement inlineRadio = driver.findElement(By.id("inlineRadio1"));
		System.out.println(driver.findElement(with(By.tagName("label")).toRightOf(inlineRadio)).getText());

	}

}
