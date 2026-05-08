import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class NewLocators2 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		
		String name="Yash";
		
		NewLocators2 l = new NewLocators2();
		String password=l.getPassword(driver);
		
		
		driver.findElement(By.id("inputUsername")).sendKeys(name);
		
		driver.findElement(By.name("inputPassword")).sendKeys(password);
		
		driver.findElement(By.id("chkboxTwo")).click();
		
		driver.findElement(By.className("submit")).click();
		
		Thread.sleep(2000);

		System.out.println(driver.findElement(By.tagName("p")).getText());
		
		Assert.assertEquals(driver.findElement(By.tagName("p")).getText(), "You are successfully logged in.");
		
		Assert.assertEquals(driver.findElement(By.xpath("//h2")).getText(), "Hello " +name+",");
		
		
		driver.findElement(By.xpath("//button[text()='Log Out']")).click();
		
		driver.close();

	}
	
	
	
	public String getPassword(WebDriver driver) throws InterruptedException
	{
		driver.get("https://rahulshettyacademy.com/locatorspractice/");
		driver.findElement(By.linkText("Forgot your password?")).click();
		driver.findElement(By.xpath("//input[@placeholder='Name']")).sendKeys("Yash");
		
		driver.findElement(By.cssSelector("input[placeholder='Email']")).sendKeys("ram@gmail.com");
		
		driver.findElement(By.xpath("//form/input[3]")).sendKeys("12345689");
		
		driver.findElement(By.cssSelector("form input:nth-child(4)")).clear();
		
		driver.findElement(By.cssSelector(".reset-pwd-btn")).click();
		
		String password =driver.findElement(By.xpath("//form/p")).getText();
		
		String upPass=password.split("'")[1].split("'")[0].trim();
		System.out.println(upPass);
		
		driver.findElement(By.xpath("//div[contains(@class,'pwd')]/button[1]")).click();
		
		Thread.sleep(2000);
		
	
		return upPass;
	}

}
