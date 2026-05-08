import org.openqa.selenium.By;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class NewFrames {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://jqueryui.com/droppable/");
		
		//driver.switchTo().frame(driver.findElement(By.cssSelector(".demo-frame")));
		
		
		driver.switchTo().frame(0);
		
		Actions a = new Actions(driver);
		
		WebElement ele=driver.findElement(By.id("draggable"));
		Point original= ele.getLocation();
		int x=original.getX();
		int y=original.getY();
		System.out.println("X offset is "+x +"Y offset is "+y);
				
				
		a.dragAndDrop(driver.findElement(By.id("draggable")), driver.findElement(By.id("droppable"))).build().perform();
		
		System.out.println("new X offset is "+ driver.findElement(By.id("draggable")).getLocation().getX());
		System.out.println("new Y offset is "+ driver.findElement(By.id("draggable")).getLocation().getY());
		
		a.dragAndDropBy(ele, -163, -25).build().perform();
		
		
		driver.switchTo().defaultContent();
		
		System.out.println(driver.findElements(By.tagName("iframe")).size());

		
		
		
		
		
		
		
		
		

	}

}
