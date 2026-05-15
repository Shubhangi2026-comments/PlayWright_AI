package abc;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Fisthello {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://rahulshettyacademy.com/client/#/auth/login");
		driver.findElement(By.id("userEmail")).sendKeys("sonawane.shubhangi812@gmail.com");
		driver.findElement(By.id("userPassword")).sendKeys("Shubhangi@2026@#");
		driver.findElement(By.name("login")).click();
		driver.getTitle();

//		driver.close();
	//	driver.quit();
		
		
        System.out.println(driver.getTitle());
	}

}
