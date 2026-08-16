package com.tests;

import com.sdet.pages.vendorportal.DashBoardPage;
import com.sdet.pages.vendorportal.LoginPage;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;

import java.util.HashMap;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

public class AbstractTest {

    protected WebDriver driver;

    @BeforeTest
    public void setDriver() {

        Logger.getLogger("org.openqa.selenium.devtools.CdpVersionFinder")
                .setLevel(Level.SEVERE);

        WebDriverManager.chromedriver().setup();

        Map<String, Object> prefs = new HashMap<>();

        prefs.put("profile.password_manager_leak_detection", false);
        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);

        ChromeOptions options = new ChromeOptions();
        options.setExperimentalOption("prefs", prefs);


        this.driver = new ChromeDriver(options);

        // Set browser viewport
        this.driver.manage().window().maximize();


    }

    @AfterTest
    public void quitDriver() {

        this.driver.quit();
    }
}
