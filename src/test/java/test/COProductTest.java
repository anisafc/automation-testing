package test;

import base.BaseTest;
import io.qameta.allure.Description;
import org.testng.Assert;
import org.testng.annotations.Test;
import page.*;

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

    @Description("Test to verify to checkout Process")
    public void checkoutProcessTest(){
        PaymentPage paymentPage = new PaymentPage(getDriver());
        //login();
        selectProduct();
        clickCheckoutCart();
        clickCOPlaceOrder();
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

    @Description ("Click Select Product")
    public void selectProduct() {
        ProductPage product = new ProductPage(getDriver());
        product.navigateProductPage();
        product.clickViewProduct();
        product.updateQuantity("5");
        product.clickAddToCart();
        product.clickViewCart();
    }

    @Description("Click Checkout Cart")
    public void clickCheckoutCart() {
        CartPage checkout = new CartPage(getDriver());
        Assert.assertEquals(checkout.verifyCount(), "5", "Tidak Sesuai Jumlahnya");
        checkout.clickProcessCheckOut();
    }

    @Description("Click CO Place Order")
    public void clickCOPlaceOrder(){
        CheckoutPage coplaceorder = new CheckoutPage((getDriver()));
        coplaceorder.inputMessages("Taruh box biasa");
        coplaceorder.clickPlaceOrder();
    }

    @Description("Click Process Payment")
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

/*    public void backHome(){
        HomePage home = new HomePage(getDriver());
        home.navigateToMenuHome();
    }*/

}
