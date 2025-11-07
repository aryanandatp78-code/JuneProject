package basepackage;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

public class FbEnvironmentDetials {
	public WebDriver driver;
	String url ="https://www.facebook.com";
	
	@BeforeClass
	public void precondition () {
		driver =new EdgeDriver();
		driver.get(url);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(40));
		
	}
	@AfterClass
	public void postcondition () {
		driver.quit();
	}
	
}
