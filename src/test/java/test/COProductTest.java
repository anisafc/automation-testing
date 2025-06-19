package test;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import page.CartPage;
import page.PaymentPage;
import page.ProductPage;

public class COProductTest extends BaseTest {
    //WebDriver driver = new ChromeDriver(); ini di disable karena sudah di deklarasi browsernya di base test

    //ini deklarasi bukan menggunakan testNG
    /*public static void main(String[] args) {
        COProductTest co = new COProductTest();
        co.login();
        co.selectProduct();
        co.checkoutCart();
        co.processPayment();
    }*/

    //ini testcase ada login sampai checkout payment dan menggunakan testNg
    @Test
    public void checkoutProcessTest(){
        PaymentPage paymentPage = new PaymentPage(getDriver());
        //login();
        selectProduct();
        checkoutCart();
        processPayment();
        Assert.assertTrue(paymentPage.isCongratsMessageDisplayed(), "Checkout Payment Failed");
    }


    /*public void login(){
        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.navigateToLogin();
        loginPage.enterUser("anisastyles@gmail.com");
        loginPage.enterPass("anisastyles");
        loginPage.clickLogin();
    }*/

    public void selectProduct() {
        ProductPage product = new ProductPage(getDriver());
        product.navigateProductPage();
        product.updateQuantity();
        product.clickViewProduct();
        product.clickViewCart();
    }

    public void checkoutCart() {
        CartPage checkout = new CartPage(getDriver());
        checkout.clickProcessCheckOut();
        checkout.inputMessage("Taruh box biasa");
        checkout.clickPlaceOrder();

    }

    public void processPayment() {
        PaymentPage pay = new PaymentPage(getDriver());
        pay.inputNameCard("Anisa Styles");
        pay.inputCardNumber("094121212");
        pay.inputCVC("094");
        pay.inputExpMonth("06");
        pay.inputExpYear("2025");
        pay.selectPayAndConfirm();
        pay.verifyPaymentSuccess("Congratulations! Your order has been confirmed!");
    }

}
