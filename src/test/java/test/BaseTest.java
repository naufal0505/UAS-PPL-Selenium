package com.praktikum.uas.test;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;

import java.time.Duration;

public class BaseTest {

    protected WebDriver driver;

    /**
     * Tujuan: Membuka browser sebelum setiap test case dijalankan.
     */
    @BeforeMethod
    public void setup() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();

        driver.manage().window().maximize();

        // Implicit wait untuk element sederhana
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        // Buka Demoblaze homepage
        driver.get("https://www.demoblaze.com/");
    }

    /**
     * Tujuan: Menutup browser setelah test selesai agar tidak menumpuk.
     */
    @AfterMethod
    public void tearDown() {
        if (driver != null) driver.quit();
    }
}
