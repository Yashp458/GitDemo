import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class NewStaticDropDown {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver= new ChromeDriver(); 
		driver.manage().window().maximize();
		
		driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
		
		WebElement staticDropDown= driver.findElement(By.id("ctl00_mainContent_DropDownListCurrency"));
		
		Select s =new Select(staticDropDown);
		
		s.selectByIndex(3);
		
		System.out.println(s.getFirstSelectedOption().getText());
		
		s.selectByVisibleText("AED");
		System.out.println(s.getFirstSelectedOption().getText());
		
		s.selectByValue("INR");
		System.out.println(s.getFirstSelectedOption().getText());
		
		
		
	

	}

}
