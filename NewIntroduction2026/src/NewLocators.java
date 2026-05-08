import java.time.Duration;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class NewLocators {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		
		
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		
		
		
		driver.get("https://rahulshettyacademy.com/locatorspractice/");
		driver.findElement(By.id("inputUsername")).sendKeys("Yash");
		
		driver.findElement(By.name("inputPassword")).sendKeys("yashp458@");
		
		driver.findElement(By.id("chkboxTwo")).click();
		
		driver.findElement(By.className("submit")).click();

		
		
		String error=driver.findElement(By.cssSelector("p.error")).getText();
		System.out.println(error);
		
		
		driver.findElement(By.linkText("Forgot your password?")).click();
		
		driver.findElement(By.xpath("//input[@placeholder='Name']")).sendKeys("Yash");
		
		driver.findElement(By.cssSelector("input[placeholder='Email']")).sendKeys("ram@gmail.com");
		
		driver.findElement(By.xpath("//input[@type='text'][2]")).clear();
		
		driver.findElement(By.cssSelector("input[type='text']:nth-child(3)")).sendKeys("karikalan@gmail.com");
		
		driver.findElement(By.xpath("//form/input[3]")).sendKeys("12345689");
		
		driver.findElement(By.cssSelector("form input:nth-child(4)")).clear();
		
		driver.findElement(By.cssSelector("input[placeholder*='Number']")).sendKeys("111222123456789");
		
		
		driver.findElement(By.cssSelector(".reset-pwd-btn")).click();
		
		
		
		System.out.println(driver.findElement(By.xpath("//form/p")).getText());
		
		
		driver.findElement(By.xpath("//div[contains(@class,'pwd')]/button[1]")).click();
		
		Thread.sleep(2000);
		
		
		driver.findElement(By.id("inputUsername")).sendKeys("Yash");
		
		driver.findElement(By.name("inputPassword")).sendKeys("rahulshettyacademy");
		
		
		driver.findElement(By.cssSelector("button[class*='submit']")).click();
		
		

	}

}
