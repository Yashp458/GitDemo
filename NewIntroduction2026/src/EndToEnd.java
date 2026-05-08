import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class EndToEnd {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver= new ChromeDriver(); 
		driver.manage().window().maximize();
		
		
		driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
		driver.findElement(By.id("ctl00_mainContent_ddl_originStation1_CTXT")).click();
		
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//a[@text='Delhi (DEL)'][1]")).click();
		
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("(//a[@text='Bengaluru (BLR)'])[2]")).click();
		
		driver.findElement(By.cssSelector("a[class*='ui-state-active']")).click();
		
		if(driver.findElement(By.id("Div1")).getAttribute("style").contains("1"))
		{
				System.out.println("It's Enabled");	
		}
		else if(driver.findElement(By.id("Div1")).getAttribute("style").contains("0.5"))
		{
			System.out.println("It's Disabled");	
		}
		
		driver.findElement(By.id("divpaxinfo")).click();
		Thread.sleep(2000);
		
		for(int i=0; i<4;i++)
		{
			driver.findElement(By.id("hrefIncAdt")).click();
		}
		
		driver.findElement(By.id("btnclosepaxoption")).click();
		
		WebElement dropDown= driver.findElement(By.id("ctl00_mainContent_DropDownListCurrency"));
		
		Select s = new Select(dropDown);
		s.selectByVisibleText("USD");
		
		driver.findElement(By.id("ctl00_mainContent_chk_friendsandfamily")).click();
		
		driver.findElement(By.name("ctl00$mainContent$btn_FindFlights")).click();
	}

}
