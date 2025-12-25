package com.praktikum.uas.test;

import com.praktikum.uas.pages.HomePage;
import com.praktikum.uas.pages.LoginPage;
import com.praktikum.uas.utils.ScreenshotUtil;
import org.testng.Assert;
import org.testng.annotations.Test;

public class UserLoginTest extends com.praktikum.testing.otomation.test.BaseTest {

    /**
     * TC_POS_AUTH_001
     * Tujuan: Memastikan user bisa login menggunakan kredensial valid.
     */
    @Test
    public void TC_POS_AUTH_001_validLogin() throws InterruptedException {

        HomePage home = new HomePage(driver);
        LoginPage login = new LoginPage(driver);

        // Step 1: Klik menu login
        home.clickLoginMenu();
        Thread.sleep(1000);

        // Step 2-4: Input username password + klik login
        login.login("testuser_uas", "Test@123");
        Thread.sleep(2000);

        // Evidence screenshot
        ScreenshotUtil.capture(driver, "TC_POS_AUTH_001");

        // Step 5: Verifikasi welcome text muncul
        Assert.assertTrue(home.getWelcomeText().contains("Welcome testuser_uas"),
                "Login gagal! Welcome text tidak tampil.");
    }
}
