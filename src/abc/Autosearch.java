package abc;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Autosearch {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stubWebDriver driver = new ChromeDriver();
		WebDriver driver = new ChromeDriver();
		driver.get("https://google.com");
		driver.findElement(By.name("q")).sendKeys("IND");
		Thread.sleep(1000);
		List <WebElement> option = driver.findElements(By.className("wM6W7d"));
		
		for(WebElement opn : option)
		{
	if(opn.getText().equalsIgnoreCase("India"))
	{
		opn.click();
	}
		}
		


	}

}
