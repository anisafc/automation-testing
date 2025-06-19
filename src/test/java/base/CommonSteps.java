package base;

import org.openqa.selenium.WebDriver;
import page.LoginPage;

public class CommonSteps {
    WebDriver driver;

    public CommonSteps(WebDriver driver){
        this.driver = driver;
    }

    public void loginToDashboard(){
        LoginPage login = new LoginPage(driver);
        login.navigateToLogin();
        login.enterUser("anisastyles@gmail.com");
        login.enterPass("anisastyles");
        login.clickLogin();
    }
}
