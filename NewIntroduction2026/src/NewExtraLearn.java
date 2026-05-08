import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class NewExtraLearn {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		WebDriver driver = new ChromeDriver();
		System.setProperty("Webdriver.chrome.driver", "C:\\Users\\YASHWANTH\\eclipse-workspace\\chromedriver.exe");
		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		
		System.out.println("the number of links are "+driver.findElements(By.tagName("a")).size());

		WebElement footer=driver.findElement(By.id("gf-BIG"));
		System.out.println("The number of links in footer section are "+footer.findElements(By.tagName("a")).size());
				
		WebElement subfoot=driver.findElement(By.xpath("(//td/ul)[1]"));
		
		for(int i=1;i<subfoot.findElements(By.tagName("a")).size(); i++)
		{
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5000));
			String click=Keys.chord(Keys.CONTROL,Keys.ENTER);
			subfoot.findElements(By.tagName("a")).get(i).sendKeys(click);
		}
		
		Set<String> window=driver.getWindowHandles();
		Iterator<String> it=window.iterator();
		while(it.hasNext()) {
			
			driver.switchTo().window(it.next());
			System.out.println(driver.getTitle());
		}
	}

}
