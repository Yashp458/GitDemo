import java.time.Duration;
import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class NewImplicitAndExplicit {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		String[] vegetables= {"Cucumber","Brocolli","Beetroot"};
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
		
		driver.get("https://rahulshettyacademy.com/seleniumPractise/#/");
		
		
		
		List itemsNeeded=Arrays.asList(vegetables);
		
		itemsReq(driver,itemsNeeded);
		
		driver.findElement(By.cssSelector(".cart-icon")).click();
		
		driver.findElement(By.xpath("//button[text()='PROCEED TO CHECKOUT']")).click();
		
		driver.findElement(By.cssSelector(".promoCode")).sendKeys("rahulshettyacademy");
		driver.findElement(By.cssSelector(".promoBtn")).click();
		
		WebDriverWait w = new WebDriverWait(driver,Duration.ofSeconds(5));
		
		w.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("span.promoInfo")));
		
		System.out.println(driver.findElement(By.cssSelector("span.promoInfo")).getText());
		
	}
	
	public static void itemsReq(WebDriver driver,List itemsNeeded)
	{
		List<WebElement>prodName=driver.findElements(By.cssSelector("h4.product-name"));
		
		for(int i=0;i<prodName.size();i++)
		{
			int j=0;
			String name=prodName.get(i).getText().split("-")[0].trim();
			if(itemsNeeded.contains(name))
			{
				driver.findElements(By.xpath("//div[@class='product-action']/button")).get(i).click();
				j++;
			}
			if(j>=itemsNeeded.size())
			{
				break;
			}
		}

	
}

}
