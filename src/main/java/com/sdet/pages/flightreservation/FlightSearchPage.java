package com.sdet.pages.flightreservation;

import com.sdet.AbstractPage;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;

public class FlightSearchPage extends AbstractPage {


    @FindBy(id = "passengers")
    private WebElement passengerSelect;

    @FindBy(id = "search-flights")
    private WebElement searchFlightsButton;

    public FlightSearchPage(WebDriver driver) {
        super(driver);
    }

    @Override
    public boolean isAt() {
        this.wait.until(ExpectedConditions.visibilityOf(this.searchFlightsButton));
        return this.searchFlightsButton.isDisplayed();
    }

    public void selectPassengers(String noOfPassengers) {

        Select passengers = new Select(this.passengerSelect);
        passengers.selectByValue(noOfPassengers);

        this.wait.until(
                ExpectedConditions.attributeToBe(
                        this.passengerSelect,
                        "value",
                        noOfPassengers
                )
        );
    }


    public void searchFlight() {

        click(this.searchFlightsButton);

    }
}
