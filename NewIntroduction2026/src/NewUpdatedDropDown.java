import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class NewUpdatedDropDown {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriver driver= new ChromeDriver(); 
		
		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
		
		driver.findElement(By.id("divpaxinfo")).click();
		
		
		Thread.sleep(2000);
		
		
		String a=driver.findElement(By.id("spanAudlt")).getText();
		
		int loop=Integer.parseInt(a);
		
		
		
		while(loop<4) {
			
			driver.findElement(By.id("hrefIncAdt")).click();
			Thread.sleep(2000);
			loop++;
		}
		
		driver.findElement(By.id("btnclosepaxoption")).click();
		
		driver.close();

	}

}
