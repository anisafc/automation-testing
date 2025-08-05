package page;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HomePage {
    WebDriver driver;
    WebDriverWait wait;

    public HomePage(WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
    }

    By menuHome = By.cssSelector("a[href='/']");

    @Step("Navigate to Menu Home")
    public void navigateToMenuHome () {
        wait.until(ExpectedConditions.elementToBeClickable(menuHome));
        driver.findElement(menuHome).click();
    }
}
