package pages;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.ElementClickInterceptedException;

import static com.codeborne.selenide.Selenide.$x;

public class HiddenLayersPage {
    private final SelenideElement greenButton = $x("//button[@id='greenButton']");

    public HiddenLayersPage clickGreenButton() {
        greenButton.click();
        return this;
    }

    public void verifyGreenButtonCannotBeClicked() {
        try {
            greenButton.toWebElement().click();
            throw new RuntimeException("Green button should not be clickable twice!");
        } catch (ElementClickInterceptedException ignored) {
            // button is not clickable as expected
        }
    }
}