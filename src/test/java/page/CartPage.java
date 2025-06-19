package page;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CartPage {
    WebDriver driver;
    WebDriverWait wait;

    public CartPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    By buttonCheckOut = By.cssSelector("a[class*='check_out']");
    By textMessage = By.cssSelector("textarea[name='message']");
    By scrollPage = By.cssSelector("a[class*='heading']");
    By inputMessage = By.cssSelector("textarea[name='message']");
    By buttonPayment = By.cssSelector("a[href='/payment']");

    public void clickProcessCheckOut(){
        wait.until(ExpectedConditions.elementToBeClickable(buttonCheckOut));
        driver.findElement(buttonCheckOut).click();
    }

    /*public void setScrollPage(String message){
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);",driver.findElement(scrollPage));

        driver.findElement(scrollPage).sendKeys(message);
    }*/

    public void inputMessage(String message){
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);",driver.findElement(inputMessage));

        driver.findElement(inputMessage).sendKeys(message);
    }

    public void clickPlaceOrder(){
        wait.until(ExpectedConditions.elementToBeClickable(buttonPayment));
        driver.findElement(buttonPayment).click();
    }

}
