import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class NewHandlingCheckBoxes {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriver driver= new ChromeDriver(); 
		System.setProperty("Webdriver.chrome.driver", "C:\\Users\\YASHWANTH\\eclipse-workspace\\chromedriver.exe");
		driver.manage().window().maximize();
		
		
		driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
		
		System.out.println(driver.findElement(By.cssSelector("input[id*='SeniorCitizenDiscount']")).isSelected());
		
		driver.findElement(By.cssSelector("input[id*='SeniorCitizenDiscount']")).click();
		
		System.out.println(driver.findElement(By.cssSelector("input[id*='SeniorCitizenDiscount']")).isSelected());
		
		int count=driver.findElements(By.xpath("//input[@type='checkbox']")).size();
		System.out.println("The total number of checkboxes are "+count);
		
		Assert.assertTrue(driver.findElement(By.cssSelector("input[id*='SeniorCitizenDiscount']")).isSelected());
		//Assert.assertTrue(driver.findElement(By.cssSelector("input[id*='SeniorCitizenDiscount']")).isSelected());
		
		
		driver.findElement(By.id("divpaxinfo")).click();
		Thread.sleep(2000);
		
		for(int i=0; i<3; i++)
		{
		
			driver.findElement(By.id("hrefIncAdt")).click();
		
		}
		System.out.println(driver.findElement(By.id("divpaxinfo")).getText());
		
		Assert.assertEquals("4 Adult", driver.findElement(By.id("divpaxinfo")).getText());
	}

}
