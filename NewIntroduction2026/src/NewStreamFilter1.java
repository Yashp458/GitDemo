import java.util.List;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class NewStreamFilter1 {
	
	

		public static void main(String[] args) {
			// TODO Auto-generated method stub

			System.setProperty("Webdriver.chrome.driver", "C:\\Users\\YASHWANTH\\eclipse-workspace\\chromedriver.exe");
			WebDriver driver = new ChromeDriver();
			driver.manage().window().maximize();
			driver.get("https://rahulshettyacademy.com/seleniumPractise/#/offers");

			driver.findElement(By.cssSelector("th[aria-label*='Veg/fruit']")).click();

			List<WebElement> originalList = driver.findElements(By.xpath("//td[1]"));

			System.out.println("==============================================");
			originalList.stream().map(s->s.getText()).forEach(s -> System.out.println(s));

			List<String> neededList = originalList.stream().map(s -> s.getText()).collect(Collectors.toList());

			System.out.println("================**********************==============================");

			neededList.stream().sorted().forEach(s -> System.out.println(s));

			List<String> sortedList = neededList.stream().sorted().collect(Collectors.toList());

			Assert.assertEquals(neededList, sortedList);

			Assert.assertTrue(neededList.equals(sortedList));
			List<String> price;
			do
			{	
			List<WebElement> newOriginalList = driver.findElements(By.xpath("//td[1]"));
			price = newOriginalList.stream().filter(s->s.getText().contains("Rice"))
					.map(s->getPriceOfVeggie(s)).collect(Collectors.toList());
			System.out.println("======================================price is below========================");
			price.stream().forEach(s->System.out.println(s));
			
			if(price.size()<1)
			{
				driver.findElement(By.cssSelector("a[aria-label='Next']")).click();
			}
		}while(price.size()<1);	

		}
		
		
		private static String getPriceOfVeggie(WebElement s) {
			// TODO Auto-generated method stub
			return s.findElement(By.xpath("following-sibling::td[1]")).getText();
			
			
			
			
		}

	}
