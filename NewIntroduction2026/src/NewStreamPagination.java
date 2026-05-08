import java.util.List;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class NewStreamPagination {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/seleniumPractise/#/offers");
		driver.findElement(By.id("search-field")).sendKeys("Wheat");
		Thread.sleep(2000);
		
		List<WebElement>veggies=driver.findElements(By.xpath("//td[1]"));
		List<WebElement> filteredList=veggies.stream().filter(veggie->veggie.getText().contains("Wheat")).collect(Collectors.toList());
	}

}
