package com.sdet;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public abstract class AbstractPage {

    protected final WebDriver driver;
    protected final WebDriverWait wait;

    public AbstractPage(WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        PageFactory.initElements(driver, this);
    }

    public abstract boolean isAt();

    protected void click(WebElement element) {

        this.wait.until(ExpectedConditions.visibilityOf(element));

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block:'center'});",
                element
        );

        this.wait.until(ExpectedConditions.elementToBeClickable(element));

        try {

            element.click();

        } catch (org.openqa.selenium.ElementClickInterceptedException e) {

            WebElement blockingElement = (WebElement) ((JavascriptExecutor) driver)
                    .executeScript(
                            "return document.elementFromPoint(" +
                                    "arguments[0], arguments[1]);",
                            element.getRect().getX() + element.getRect().getWidth() / 2,
                            element.getRect().getY() + element.getRect().getHeight() / 2
                    );

            System.out.println(
                    "========== BLOCKING ELEMENT =========="
            );

            System.out.println(
                    blockingElement.getAttribute("outerHTML")
            );

            System.out.println(
                    "======================================="
            );

            throw e;
        }
    }
}
