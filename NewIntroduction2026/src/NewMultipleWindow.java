import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.Set;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class NewMultipleWindow {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub

		
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/angularpractice/");
		
		
		
		driver.switchTo().newWindow(WindowType.TAB);
		
		Set<String> win=driver.getWindowHandles();
		
		Iterator<String> it=win.iterator();
		
		String parent=it.next();
		String child=it.next();
		
		
		driver.switchTo().window(child);
		
		
		driver.get("https://rahulshettyacademy.com/");
		
		driver.switchTo().window(parent);
		
		WebElement name=driver.findElement(By.name("name"));
		
		File src=name.getScreenshotAs(OutputType.FILE);
		
		FileUtils.copyFile(src, new File("short.png"));
		
		System.out.println(name.getRect().getDimension().getHeight());
		System.out.println(name.getRect().getDimension().getWidth());
	}

}
