package testpackage;



import org.testng.annotations.Test;

import basepackage.FbEnvironmentDetials;
import pagepackage.FbLoginPage;

public class FbLoginTestActivity extends FbEnvironmentDetials {

    @Test
    public void fbLoginTest() throws InterruptedException {
        FbLoginPage fb = new FbLoginPage(driver);
        fb.setValues("arya@gmail.com", "abc");
        fb.fbloginbtn();
    }
}
