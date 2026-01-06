package TestNG_projects;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class double_click1 {
	
	WebDriver driver;
	
	@BeforeTest
	public void btest() {
		driver = new ChromeDriver();
		driver.get("https://demo.guru99.com/test/simple_context_menu.html");
		
	}
	
	@Test
	public void test() {
		WebElement r = driver.findElement(By.xpath("//*[@id=\"authentication\"]/span"));
		Actions act = new Actions(driver);
		act.contextClick(r).perform();
		driver.findElement(By.xpath("//*[@id=\"authentication\"]/ul/li[2]/span")).click();
		Alert a = driver.switchTo().alert();
		a.accept();
		
		WebElement dob = driver.findElement(By.xpath("//*[@id=\"authentication\"]/button"));
		act.doubleClick(dob).perform();
		a.accept();
		
		
		
	}
	
	@AfterTest
	public void atest() { 
		
	}

}
