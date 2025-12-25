package com.praktikum.uas.test;

import com.praktikum.uas.pages.CartPage;
import com.praktikum.uas.pages.HomePage;
import com.praktikum.uas.pages.ProductPage;
import com.praktikum.uas.utils.ScreenshotUtil;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * TC_POS_CART_002
 * Tujuan: Memastikan user bisa menambahkan produk ke cart.
 */
public class ShoppingCartTest extends BaseTest {

    @Test
    public void TC_POS_CART_002_addProductToCart() throws InterruptedException {

        // Inisialisasi Page Object
        HomePage home = new HomePage(driver);
        ProductPage product = new ProductPage(driver);
        CartPage cart = new CartPage(driver);

        // Step 1: Klik produk pertama di homepage
        home.openFirstProduct();
        Thread.sleep(1000);

        // Step 2-3: Klik Add to cart + accept alert
        product.addToCart();
        Thread.sleep(1000);

        // Step 4: Masuk halaman cart
        home.clickCartMenu();
        Thread.sleep(2000);

        // Evidence screenshot
        ScreenshotUtil.capture(driver, "TC_POS_CART_002");

        // Step 5: Verifikasi produk ada di cart
        Assert.assertTrue(cart.isProductInCart(),
                "Produk tidak muncul di Cart setelah Add to cart.");
    }
}
