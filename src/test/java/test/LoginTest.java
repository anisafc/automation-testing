package test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import page.CartPage;
import page.LoginPage;
import page.PaymentPage;
import page.ProductPage;

public class LoginTest {
    WebDriver driver = new ChromeDriver();

    public static void main(String[] args){
        LoginTest lt = new LoginTest();
        lt.validLoginTest();
        lt.selectProduct();
        lt.checkoutCart();
        lt.processPayment();
    }


    //test cases
    private void validLoginTest(){
        LoginPage masok = new LoginPage(driver);
        masok.navigateToLogin();
        masok.enterUser("anisastyles@gmail.com");
        masok.enterPass("anisastyles");
        masok.clickLogin();
        masok.loginSuccess();
    }

    public void selectProduct() {
        ProductPage product = new ProductPage(driver);
        product.navigateProductPage();
        product.clickViewProduct();
        product.clickViewCart();
        //product.AddedCart();
    }

    public void checkoutCart() {
        CartPage checkout = new CartPage(driver);
        checkout.clickProcessCheckOut();
        //checkout.inputMessage("Taruh box biasa");
        //checkout.clickPlaceOrder();

    }

    public void processPayment() {
        PaymentPage pay = new PaymentPage(driver);
        pay.inputNameCard("Anisa Styles");
        pay.inputCardNumber("094121212");
        pay.inputCVC("094");
        pay.inputExpMonth("06");
        pay.inputExpYear("2025");
        pay.selectPayAndConfirm();
        pay.verifyPaymentSuccess("Congratulations! Your order has been confirmed!");
    }

}
