package pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.$x;

public class DynamicIDPage {
    private final SelenideElement buttonWithDynamicID = $x("//button[@class='btn btn-primary']");

    public void clickButtonWithDynamicID() {
        buttonWithDynamicID.click();
    }
}