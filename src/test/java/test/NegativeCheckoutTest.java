package com.praktikum.uas.test;

import com.praktikum.uas.pages.*;
import com.praktikum.uas.utils.ScreenshotUtil;
import org.testng.Assert;
import org.testng.annotations.Test;

public class NegativeCheckoutTest extends com.praktikum.testing.otomation.test.BaseTest {

    /**
     * TC_NEG_CHECKOUT_003
     * Tujuan: Membuktikan bug validasi checkout.
     * Expected: sistem menolak submit jika field Country/City/Month/Year kosong.
     * Actual: sistem tetap sukses.
     */
    @Test
    public void TC_NEG_CHECKOUT_003_checkoutShouldFailButActuallyPass() throws InterruptedException {

        com.praktikum.uas.pages.HomePage home = new com.praktikum.uas.pages.HomePage(driver);
        com.praktikum.uas.pages.ProductPage product = new com.praktikum.uas.ProductPage(driver);
        com.praktikum.uas.pages.CartPage cart = new com.praktikum.uas.pages.CartPage(driver);
        com.praktikum.uas.pages.CheckoutPage checkout = new com.praktikum.uas.pages.CheckoutPage(driver);

        // Add 1 item to cart
        home.openFirstProduct();
        Thread.sleep(1000);

        product.addToCart();
        Thread.sleep(1000);

        // Masuk cart
        home.clickCartMenu();
        Thread.sleep(2000);

        // Klik Place Order
        cart.clickPlaceOrder();
        Thread.sleep(1000);

        // Isi hanya Name & Credit Card (field lain kosong)
        checkout.fillNameAndCardOnly("Naufal", "4111111111111111");

        // Klik Purchase
        checkout.clickPurchase();
        Thread.sleep(1500);

        // Evidence screenshot
        ScreenshotUtil.capture(driver, "TC_NEG_CHECKOUT_003");

        String message = checkout.getSuccessMessage();

        /**
         * Assertion dibuat gagal jika muncul pesan sukses.
         * Karena ini test negatif, seharusnya tidak ada popup sukses.
         * Jika sukses muncul, berarti bug terjadi.
         */
        Assert.assertFalse(message.contains("Thank you for your purchase"),
                "BUG FOUND: Checkout sukses walaupun field Country/City/Month/Year kosong!");
    }
}
