package pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.$x;
import static com.codeborne.selenide.Selenide.switchTo;
import static org.junit.jupiter.api.Assertions.assertEquals;


public class ClassAttributePage {
    private final SelenideElement blueButton = $x("//button[contains(concat(' ', normalize-space(@class), ' '), ' btn-primary ')]");

    public void clickBlueButtonAndAcceptAlert() {
        blueButton.click();

        String alertText = switchTo().alert().getText();
        assertEquals("Primary button pressed", alertText);

        switchTo().alert().accept();
    }
}