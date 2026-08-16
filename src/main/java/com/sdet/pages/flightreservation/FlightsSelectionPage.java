package com.sdet.pages.flightreservation;

import com.sdet.AbstractPage;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

public class FlightsSelectionPage extends AbstractPage {

    //selecting random
    @FindBy(name = "departure-flight")
    private List<WebElement> departureFlightOptions;

    @FindBy(name = "arrival-flight")
    private List<WebElement> arrivalFlightOptions;

    @FindBy(id = "confirm-flights")
    private WebElement confirmFlightsButton;


    public FlightsSelectionPage(WebDriver driver) {
        super(driver);
    }

    @Override
    public boolean isAt() {
        this.wait.until(ExpectedConditions.visibilityOf(this.confirmFlightsButton));
        return this.confirmFlightsButton.isDisplayed();
    }

    public void selectFlights() {

        int random = ThreadLocalRandom.current()
                .nextInt(0, departureFlightOptions.size());

        click(departureFlightOptions.get(random));

        WebElement arrivalFlight = arrivalFlightOptions.get(random);

        click(arrivalFlight);
    }

    public void confirmFlightsButton() {

        this.wait.until(
                ExpectedConditions.elementToBeClickable(
                        this.confirmFlightsButton));

        click(this.confirmFlightsButton);
    }
}
