package com.interview.task4;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.time.Duration;

public class BaseUITest {


    protected WebDriver driver;


    @BeforeMethod
    public void initDriver() {
        WebDriverManager.chromedriver().cachePath(".drivers").setup();

        ChromeOptions chromeOptions = new ChromeOptions();
        chromeOptions.addArguments("--remote-allow-origins=*");

        this.driver = new ChromeDriver(chromeOptions);
        this.driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(0));
        this.driver.manage().window().maximize();
    }


    @AfterMethod
    public void closeDriver() {
        if (this.driver != null) {
            this.driver.quit();
        }
    }


}
