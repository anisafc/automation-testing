package page;

import io.qameta.allure.Step;
import net.bytebuddy.description.type.TypeDescription;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CheckoutPage {
    WebDriver driver;
    WebDriverWait wait;

    public CheckoutPage(WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    By textAreaMessage = By.cssSelector("textarea[name='message']");
    By buttonPlaceOrder = By. cssSelector("a[href='/payment']");

    @Step("Input Messages of Cart")
    public void inputMessages(String message){
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);",driver.findElement(textAreaMessage));
        driver.findElement(textAreaMessage).sendKeys(message);
    }

    @Step("Click Button Place Order")
    public void clickPlaceOrder() {
        wait.until(ExpectedConditions.elementToBeClickable(buttonPlaceOrder));
        driver.findElement(buttonPlaceOrder).click();
    }
}
