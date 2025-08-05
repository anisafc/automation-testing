package page;

import io.qameta.allure.Step;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ProductPage {
        WebDriver driver;
        WebDriverWait wait;

        public ProductPage(WebDriver driver){
            this.driver=driver;
            this.wait = new WebDriverWait(driver, Duration.ofSeconds(45));
        }

        By menuProducts = By.cssSelector("a[href='/products']");
        //By scrollPage = By.id("submit_search");
        By viewProduct = By.cssSelector("a[href='/product_details/2']");
        By menTshirt = By.cssSelector("a[data-product-id='2']"); //ini click produknya
        By viewCart = By.cssSelector("a[href='/view_cart']");
        By inputQuantity = By.id("quantity");
        By addToCart = By.cssSelector("button[class = 'btn btn-default cart']");

        @Step("Go to Product Page")
        public void navigateProductPage () {
            wait.until(ExpectedConditions.elementToBeClickable(driver.findElement(menuProducts))).click();
        }

        @Step("Click View Product")
        public void clickViewProduct(){
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].scrollIntoView(true);", driver.findElement(viewProduct));

            wait.until(ExpectedConditions.elementToBeClickable(driver.findElement(viewProduct))).click();
        }

        @Step ("Update Quantity")
         public void updateQuantity(String count) {
            wait.until(ExpectedConditions.elementToBeClickable(driver.findElement(inputQuantity))).clear();
            driver.findElement(inputQuantity).sendKeys(count);
         }

        @Step("Click Add to Cart")
        public void clickAddToCart() {
            wait.until(ExpectedConditions.elementToBeClickable(driver.findElement(addToCart))).click();
        }

         public void clickViewCart(){
            wait.until((ExpectedConditions.elementToBeClickable(driver.findElement(viewCart)))).click();
        }

        //public void clickViewProduct(){
        //    wait.until(ExpectedConditions.urlContains("/products"));
        //    wait.until(ExpectedConditions.elementToBeClickable(menTshirt)).click();
        //    /*List<WebElement> Tshirt = driver.findElements(menTshirt);

        //    JavascriptExecutor js = (JavascriptExecutor) driver;
        //    js.executeScript("arguments[0].scrollIntoView(true);", driver.findElements(scrollPage).get(0));
        //            Tshirt.get(0).click();*/
        //}


    /*public void clickViewCart(){
            //List<WebElement> cart = driver.findElements(viewCart); bisa pakai ini langsung
            wait.until(ExpectedConditions.elementToBeClickable(driver.findElement(viewCart))).click();
            //cart.get(5).click();
        }*/

    /*error*/
       /* public void AddedCart(){
            wait.until(ExpectedConditions.urlContains("/view_cart"));
            String text = driver.findElement(popupViewCart).getText();
        }*/

}