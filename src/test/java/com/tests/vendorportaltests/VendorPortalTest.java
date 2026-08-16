package com.tests.vendorportaltests;

import com.sdet.pages.vendorportal.DashBoardPage;
import com.sdet.pages.vendorportal.LoginPage;
import com.sdet.pages.vendorportal.model.VendorPortalTestData;
import com.tests.AbstractTest;
import com.tests.util.JsonUtil;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class VendorPortalTest extends AbstractTest {


    private LoginPage loginPage;
    private DashBoardPage dashBoardPage;
    private VendorPortalTestData testData;

    @BeforeTest
    @Parameters("testDataPath")
    public void setPageObjects(String testDataPath) {

        this.loginPage = new LoginPage(driver);
        this.dashBoardPage = new DashBoardPage(driver);
        this.testData = JsonUtil.getTestData(testDataPath, VendorPortalTestData.class);
    }

    @Test
    public void loginTest() {



        loginPage.goTo("https://d1uh9e7cu07ukd.cloudfront.net/selenium-docker/vendor-app/index.html");
        Assert.assertTrue(loginPage.isAt());
        loginPage.login(testData.username(), testData.password());


    }

    @Test(dependsOnMethods = "loginTest")
    public void dashBoardTest() {


        Assert.assertTrue(dashBoardPage.isAt());

        //finance metrics
        Assert.assertEquals(dashBoardPage.getMonthlyEarning(), testData.monthlyEarning());

        //....other metrics
        Assert.assertEquals(dashBoardPage.getAnnualEarning(), testData.annualEarning());
        Assert.assertEquals(dashBoardPage.getProfitMargin(), testData.profitMargin());
        Assert.assertEquals(dashBoardPage.getAvailableInventory(), testData.availableInventory());

        //order history page
        dashBoardPage.searchOrderHistoryBy(testData.searchKeyword());
        Assert.assertEquals(dashBoardPage.getSearchResultsCount(), testData.searchResultsCount());



    }


    @Test(dependsOnMethods = "dashBoardTest")
    public void logoutTest() {
        //logout
        dashBoardPage.logout();
        Assert.assertTrue(loginPage.isAt());

    }


}
