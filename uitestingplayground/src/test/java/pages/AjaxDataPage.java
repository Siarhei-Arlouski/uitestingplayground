package pages;

import com.codeborne.selenide.SelenideElement;
import org.junit.jupiter.api.Assertions;

import java.time.Duration;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$x;

public class AjaxDataPage {
    private final SelenideElement ajaxButton = $x("//button[@id='ajaxButton']");
    private final SelenideElement ajaxLabel = $x("//p[@class='bg-success']");

    public AjaxDataPage clickAjaxButton() {
        ajaxButton.click();
        return this;
    }

    public void waitForLabelVisible() {
        ajaxLabel.shouldBe(visible, Duration.ofSeconds(30));
    }

    public String getLabelText() {
        waitForLabelVisible();
        return ajaxLabel.getText();
    }

    public void verifyLabelText() {
        Assertions.assertEquals("Data loaded with AJAX get request.", getLabelText());
    }
}