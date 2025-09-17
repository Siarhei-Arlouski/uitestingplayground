package pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.cssValue;
import static com.codeborne.selenide.Selenide.$x;

public class ClickPage {
    private final SelenideElement buttonThatIgnoresClickEvent = $x("//button[@id='badButton']");

    public ClickPage clickButtonThatIgnoresClickEvent() {
        buttonThatIgnoresClickEvent.click();
        return this;
    }

    public void verifyButtonBecameGreen() {
        buttonThatIgnoresClickEvent.shouldHave(cssValue("background-color", "rgba(33, 136, 56, 1)"));
    }
}