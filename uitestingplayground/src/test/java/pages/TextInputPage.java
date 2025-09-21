package pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.exactText;
import static com.codeborne.selenide.Selenide.$x;

public class TextInputPage {
    private final SelenideElement textInputField = $x("//input[@class='form-control']");
    private final SelenideElement button = $x("//button[@class='btn btn-primary']");
    private String expectedButtonName;

    public TextInputPage enterButtonName(String buttonName) {
        textInputField.setValue(buttonName);
        expectedButtonName = buttonName;
        return this;
    }

    public TextInputPage clickButton() {
        button.click();
        return this;
    }

    public void verifyButtonName() {
        button.shouldHave(exactText(expectedButtonName));
    }
}