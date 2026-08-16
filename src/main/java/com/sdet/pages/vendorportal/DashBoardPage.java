package com.sdet.pages.vendorportal;

import com.sdet.AbstractPage;
import org.openqa.selenium.Alert;
import org.openqa.selenium.NoAlertPresentException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class DashBoardPage extends AbstractPage {

    //logger
    private static final Logger log = LoggerFactory.getLogger(DashBoardPage.class);

    @FindBy(id = "monthly-earning")
    private WebElement monthlyEarningElement;

    @FindBy(id = "annual-earning")
    private WebElement annualEarningElement;

    @FindBy(id = "profit-margin")
    private WebElement profitMarginElement;

    @FindBy(id = "available-inventory")
    private WebElement availableInventoryElement;

    @FindBy(css = "#dataTable_filter input")
    private WebElement searchInput;

    //extract search Results text(no of rows
    @FindBy(id = "dataTable_info")
    private WebElement searchResultsCountElement;

    //to click profile

    @FindBy(css = "img.img-profile")
    private WebElement userProfilePictureElement;

    //prefer id/name/css -> in this order

    @FindBy(linkText = "Logout")
    private WebElement logoutLink;


    @FindBy(css = "#logoutModal a")
    private WebElement modalLogoutButton;


    Alert alert;





    public DashBoardPage(WebDriver driver) {
        super(driver);
    }

    @Override
    public boolean isAt() {
        this.wait.until(ExpectedConditions.visibilityOf(this.monthlyEarningElement));
        return this.monthlyEarningElement.isDisplayed();
    }

    public String getMonthlyEarning() {
        return this.monthlyEarningElement.getText();
    }

    public String getAnnualEarning() {
        return this.annualEarningElement.getText();
    }

    public String getProfitMargin() {

        return this.profitMarginElement.getText();
    }

    public String getAvailableInventory() {
        return this.availableInventoryElement.getText();
    }


    //search with keyword
    public void searchOrderHistoryBy(String keyword) {

        this.searchInput.sendKeys(keyword);
    }

    //get results count
    public int getSearchResultsCount() {

        String resultsText = this.searchResultsCountElement.getText();
        String[] arr = resultsText.split(" ");
        int count = Integer.parseInt(arr[5]);
        log.info("Results count: {}", count);
        return count;
    }

    public void logout() {

        this.userProfilePictureElement.click();
        this.wait.until(ExpectedConditions.visibilityOf(logoutLink));
        this.logoutLink.click();
        this.wait.until(ExpectedConditions.visibilityOf((modalLogoutButton)));
        this.modalLogoutButton.click();


    }

}
