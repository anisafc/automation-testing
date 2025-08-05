package page;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class PaymentPage {
    WebDriver driver;
    WebDriverWait wait;

    public PaymentPage(WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));

    }

    By nameCard = By.name("name_on_card");
    By cardNumber = By.name("card_number");
    By cvcNo = By.name("cvc");
    By expMonth = By.name("expiry_month");
    By expYear = By.name("expiry_year");
    By buttonPay = By.id("submit");
    By congrats = By.tagName("p");
    By orderPlaced = By.tagName("b");

    @Step("Input Name Card")
    public void inputNameCard(String name){
        wait.until(ExpectedConditions.urlContains("/payment"));
        wait.until(ExpectedConditions.visibilityOfElementLocated(nameCard));
        driver.findElement(nameCard).sendKeys(name);
    }

    @Step("Input Card Number")
    public void inputCardNumber(String number){
        wait.until(ExpectedConditions.visibilityOfElementLocated(cardNumber));
        driver.findElement(cardNumber).sendKeys(number);
    }

    @Step("Input CVC")
    public void inputCVC(String number){
        wait.until(ExpectedConditions.visibilityOfElementLocated(cvcNo));
        driver.findElement(cvcNo).sendKeys(number);
    }

    @Step("Input Expired Month")
    public void inputExpMonth(String month){
        wait.until(ExpectedConditions.visibilityOfElementLocated(expMonth));
        driver.findElement(expMonth).sendKeys(month);
    }

    @Step("Input Expired Year")
    public void inputExpYear(String year){
        wait.until(ExpectedConditions.visibilityOfElementLocated(expYear));
        driver.findElement(expYear).sendKeys(year);
    }

    @Step("Select Pay and Confirm")
    public void selectPayAndConfirm(){
        wait.until(ExpectedConditions.elementToBeClickable(buttonPay));
        driver.findElement(buttonPay).click();
    }

    @Step("Verify Payment Success")
    public void verifyPaymentSuccess(String successText){
        //wait.until(ExpectedConditions.urlContains("/payment_done"));
        String orderSucceed = driver.findElement(orderPlaced).getText();
        String textCongrats = driver.findElement(congrats).getText();
        if (textCongrats.equals(successText)){
            System.out.println(textCongrats);
        } else {
            System.out.println("Gabisa verifikasi " + textCongrats);
        }
    }

    @Step ("Verify Messages Congratulations")
    public boolean isCongratsMessageDisplayed(){
        wait.until(ExpectedConditions.visibilityOfElementLocated(congrats));
        return driver.findElement(congrats).isDisplayed();
    }

}
