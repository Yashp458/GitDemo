import java.io.File;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Proxy;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;

public class NewBroken {

	public static void main(String[] args) throws IOException, URISyntaxException {
		// TODO Auto-generated method stub
		
		ChromeOptions op= new ChromeOptions();
		op.setAcceptInsecureCerts(true);
		
		WebDriver driver = new ChromeDriver(op);

		Proxy proxy = new Proxy();
		proxy.setHttpProxy("1231564");
		
		op.setCapability("proxy", proxy);
		
		op.setExperimentalOption("excludeSwitches", Arrays.asList("disable-popup-blocking"));
		
		Map<String, Object> prefs= new HashMap<String, Object>();
		prefs.put("dwonload.default_directory", "path");
		
		op.setExperimentalOption("prefs", prefs);
		
		
		File src=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		
		FileUtils.copyFile(src, new File("D://screen.png"));
		
		driver.get("https://rahulshettyacademy.com/AutomationPractice/#");
		
		driver.manage().window().maximize();
		
		WebElement foot=driver.findElement(By.cssSelector("#gf-BIG"));
		
		List<WebElement>links=foot.findElements(By.tagName("a"));
		
		SoftAssert a = new SoftAssert();
		
		for(int i=0;i<links.size();i++)
		{
			String url=links.get(i).getAttribute("href");
			HttpURLConnection conn=(HttpURLConnection)new URI(url).toURL().openConnection();
			conn.setRequestMethod("HEAD");
			conn.connect();
			if(conn.getResponseCode()<400)
			{
				System.out.println("The title is "+links.get(i).getText()+" is not broken with status code is "+conn.getResponseCode());
			}
			else if(conn.getResponseCode()>=400)
			{
				
				a.assertTrue(conn.getResponseCode()<400, "The link is broken with response code"+conn.getResponseCode());
			}
			
			
		
		}
		a.assertAll();

	}

}
