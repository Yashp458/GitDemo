import java.io.File;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.Proxy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class NewSSLCheck {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ChromeOptions option = new ChromeOptions();
		
		option.setAcceptInsecureCerts(true);
		
		WebDriver driver = new ChromeDriver(option);
		driver.manage().window().maximize();
		driver.get("https://expired.badssl.com/");
		
		System.out.println(driver.getTitle());
		
		Proxy proxy= new Proxy();
		proxy.setHttpProxy("ip-address4444");
		
		option.setCapability("proxy", proxy);
		
		option.addExtensions(new File("/path/to/extentions.crx"));
		
		
		option.setExperimentalOption("excludeSwitches", Arrays.asList("disable-popup-blocking"));
		
		
		Map<String,Object>prefs= new HashMap<String, Object>();
		
		prefs.put("download.default_directory", "/directory/path");
		
		option.setExperimentalOption("prefs", prefs);
		
		
		driver.manage().window().minimize();
		
		driver.manage().deleteCookieNamed("");
		
		driver.navigate().forward();
		driver.navigate().back();
		driver.navigate().to("");
		driver.navigate().refresh();
		
		driver.manage().window().fullscreen();

	}

}
