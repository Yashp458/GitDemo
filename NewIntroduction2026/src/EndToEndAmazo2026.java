import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class EndToEndAmazo2026 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();

		driver.manage().window().maximize();

		String[] expectedVeggies = { "Beetroot", "Cucumber", "Brocolli","Carrot" };

		driver.get("https://rahulshettyacademy.com/seleniumPractise/#/");

		List<WebElement> veggie = driver.findElements(By.cssSelector("h4.product-name"));

		Thread.sleep(2000);
		int j=0;

		List itemsneeded=Arrays.asList(expectedVeggies);
		for (int i = 0; i < veggie.size(); i++) {
			
			String name=veggie.get(i).getText().split("-")[0].trim();
			if (itemsneeded.contains(name)) {
				driver.findElements(By.xpath("//div[@class='product-action']/button")).get(i).click();
				
				j++;
			}
			
			if(j>=expectedVeggies.length)
			{
				break;
			}
		}
		
		

		//Thread.sleep(5000);

		//driver.close();
	}

}
