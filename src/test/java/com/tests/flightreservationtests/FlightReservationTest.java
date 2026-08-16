package com.tests.flightreservationtests;

import com.sdet.pages.flightreservation.*;
import com.sdet.pages.flightreservation.model.FlightReservationTestData;
import com.tests.AbstractTest;
import com.tests.util.JsonUtil;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;



public class FlightReservationTest extends AbstractTest {



    private FlightReservationTestData testData;

    //commented out params
//   public void setParameters(String noOfPassengers, String expectedPrice)
    @BeforeTest
    @Parameters("testDataPath")
    public void setParameters(String testDataPath) {

        this.testData = JsonUtil.getTestData(testDataPath, FlightReservationTestData.class);




    }

    @Test
    public void userRegistrationTest() {

        RegistrationPage registrationPage = new RegistrationPage(driver);
        registrationPage.goTo("https://d1uh9e7cu07ukd.cloudfront.net/selenium-docker/reservation-app/index.html");
        Assert.assertTrue(registrationPage.isAt());

        registrationPage.enterUserDetails(testData.firstName(), testData.lastName());
        registrationPage.enterUserCredentials(testData.email(), testData.password());
        registrationPage.enterAddress(testData.street(), testData.city(), testData.zip());
        registrationPage.register();


    }

    @Test(dependsOnMethods = "userRegistrationTest")
    public void registrationConfirmationTest() {

        RegistrationConfirmationPage registrationConfirmationPage = new RegistrationConfirmationPage(driver);
        Assert.assertTrue(registrationConfirmationPage.isAt());
        Assert.assertEquals(registrationConfirmationPage.getFirstName(), testData.firstName());
        registrationConfirmationPage.goToFlightsSearch();

    }

    @Test(dependsOnMethods = "registrationConfirmationTest")
    public void flightSearchTest() {

        FlightSearchPage flightSearchPage = new FlightSearchPage(driver);
        Assert.assertTrue(flightSearchPage.isAt());

        flightSearchPage.selectPassengers(testData.passengersCount()); //3
        flightSearchPage.searchFlight();

    }

    @Test(dependsOnMethods = "flightSearchTest")
    public void flightsSelectionTest() {

        FlightsSelectionPage flightsSelectionPage = new FlightsSelectionPage(driver);
        Assert.assertTrue(flightsSelectionPage.isAt());

        flightsSelectionPage.selectFlights();
        flightsSelectionPage.confirmFlightsButton();


    }

    @Test(dependsOnMethods = "flightsSelectionTest")
    public void flightConfirmationTest() {

        FlightConfirmationPage flightConfirmationPage = new FlightConfirmationPage(driver);
        Assert.assertTrue(flightConfirmationPage.isAt());
        Assert.assertEquals(flightConfirmationPage.getPrice(), testData.expectedPrice()); //$1753 USD



    }

    @AfterTest
    public void quitDriver() {

        this.driver.quit();
    }
}
