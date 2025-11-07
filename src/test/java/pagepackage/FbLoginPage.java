package pagepackage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class FbLoginPage {
WebDriver driver;
 
public FbLoginPage(WebDriver driver) {
	this.driver=driver;
}
 	@FindBy(id="email")
 	WebElement fbEmail;
 	
 	@FindBy(name="pass")
 	WebElement fbPass;
 	
 	@FindBy(name="login")
 	WebElement fbLogin;
 	
 //action method
 	public void setValues(String email,String pass) {
 		fbEmail.sendKeys(email);
 		fbPass.sendKeys(pass);
 	}
public void fbloginbtn () {
	fbLogin.click();
}
 	
}
