package pages;

import com.codeborne.selenide.SelenideElement;

import java.time.Duration;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$x;

public class ClientSideDelayPage {
    private final SelenideElement clientSideLogicButton = $x("//button[@id='ajaxButton']");
    private final SelenideElement label = $x("//p[@class='bg-success']");

    public ClientSideDelayPage clickClientSideLogicButton() {
        clientSideLogicButton.click();
        return this;
    }

    public void waitForLabelAppearance() {
        label.shouldBe(visible, Duration.ofSeconds(20));
    }

    public void clickLabel() {
        waitForLabelAppearance();
        label.click();
    }
}
