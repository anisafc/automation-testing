package page;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {
    WebDriver driver;
    WebDriverWait wait;

    public LoginPage(WebDriver driver){
        this.driver=driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
    }

    By userName = By.cssSelector("input[data-qa='login-email']");
    By password = By.cssSelector("input[data-qa='login-password']");
    By loginButton = By.cssSelector("button[data-qa='login-button']");
    By userLogged = By.tagName("b");

    public void navigateToLogin(){
        String URL = "https://www.automationexercise.com/login";
        driver.get(URL);
        driver.manage().window().maximize();
        wait.until(ExpectedConditions.urlToBe(URL));
    }

    /*action*/

    @Step("Users Enter Username")
    public void enterUser(String user){
        wait.until(ExpectedConditions.elementToBeClickable(driver.findElement(userName)));
        driver.findElement(userName).sendKeys(user);
    }

    @Step("Users Enter Password")
    public void enterPass(String pass){
        wait.until(ExpectedConditions.elementToBeClickable(driver.findElement(password)));
        driver.findElement(password).sendKeys(pass);
    }

    @Step("Click Button Login")
    public void clickLogin(){
        wait.until(ExpectedConditions.elementToBeClickable(driver.findElement(loginButton)));
        driver.findElement(loginButton).click();
    }

    @Step("Verify Login Success")
    public void loginSuccess(){
        wait.until(ExpectedConditions.elementToBeClickable(driver.findElement(userLogged)));
        String account = driver.findElement(userLogged).getText();
        if (account.equals("anisa styles")) {
            System.out.println("LOGIN SUKSES DONG");
        } else {
            throw new AssertionError("ERROR DEH " + "Acctual Account is " + account);
        }
    }

    public void LoginFailed(){
    }
}
