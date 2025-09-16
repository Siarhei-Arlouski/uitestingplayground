package pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$x;

public class LoadDelayPage {
    private final SelenideElement button = $x("//button[@class='btn btn-primary']");

    public void verifyButtonVisibleAfterLoad() {
        button.shouldBe(visible);
    }
}
