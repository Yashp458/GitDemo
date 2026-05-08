import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class NewScroll {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		
		JavascriptExecutor js = (JavascriptExecutor)driver;
		
	    Thread.sleep(2000);
		
		js.executeScript("window.scrollBy(0,600)");
		
		Thread.sleep(2000);
		
		js.executeScript("document.querySelector('.tableFixHead').scrollTop=5000");
		
		
		Thread.sleep(2000);
		
		List<WebElement> count=driver.findElements(By.xpath("//div[@class='tableFixHead']//tr/td[4]"));
		
		int total=0;
		for(int i=0;i<count.size();i++) {
			
			total=total+Integer.parseInt(count.get(i).getText());
		}
		System.out.println("Total count is "+total);
		
		

		System.out.println("Total Actual is "+Integer.parseInt(driver.findElement(By.cssSelector(".totalAmount")).getText().split(":")[1].trim()));
		
		Assert.assertEquals(total, Integer.parseInt(driver.findElement(By.cssSelector(".totalAmount")).getText().split(":")[1].trim()));
		
		driver.close();

	}

}
