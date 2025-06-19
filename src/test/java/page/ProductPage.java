package page;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ProductPage {
        WebDriver driver;
        WebDriverWait wait;

        //hallo
        public ProductPage(WebDriver driver){
            this.driver=driver;
            this.wait = new WebDriverWait(driver, Duration.ofSeconds(45));
        }

        By menuProducts = By.cssSelector("a[href='/products']");
        //By scrollPage = By.id("submit_search");
        By menTshirt = By.cssSelector("a[data-product-id='2']");
        By viewCart = By.cssSelector("a[href='/view_cart']");
        //By popupViewCart = By.cssSelector("li[class='active']");
        By inputQuantity = By.id("quantity");
        By addToCart = By.cssSelector("a[btn btn-default cart]");

        public void navigateProductPage () {
            wait.until(ExpectedConditions.visibilityOfElementLocated(menuProducts));
            driver.findElement(menuProducts).click();
        }

        public void clickViewProduct(){
            wait.until(ExpectedConditions.urlContains("/products"));
            wait.until(ExpectedConditions.elementToBeClickable(menTshirt)).click();
            /*List<WebElement> Tshirt = driver.findElements(menTshirt);

            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].scrollIntoView(true);", driver.findElements(scrollPage).get(0));
                    Tshirt.get(0).click();*/
        }

    public void updateQuantity() {
        wait.until(ExpectedConditions.elementToBeClickable(driver.findElement(inputQuantity))).clear();
        driver.findElement(inputQuantity).sendKeys("5");
    }

    public void clickAddToCart(){
            wait.until(ExpectedConditions.elementToBeClickable(driver.findElement(addToCart))).click();
    }

    public void clickViewCart(){
            //List<WebElement> cart = driver.findElements(viewCart); bisa pakai ini langsung
            wait.until(ExpectedConditions.elementToBeClickable(driver.findElement(viewCart))).click();
            //cart.get(5).click();
        }


    /*error*/
       /* public void AddedCart(){
            wait.until(ExpectedConditions.urlContains("/view_cart"));
            String text = driver.findElement(popupViewCart).getText();
        }*/

}