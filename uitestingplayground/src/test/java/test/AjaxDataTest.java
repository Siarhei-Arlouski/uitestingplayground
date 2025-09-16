package test;

import org.junit.jupiter.api.Test;
import pages.MainPage;

import static com.codeborne.selenide.Selenide.open;

public class AjaxDataTest {

    @Test
    void testValidationLabelText() {
        MainPage mainPage = open("http://uitestingplayground.com/", MainPage.class);

        mainPage.openAjaxDataPage()
                .clickAjaxButton()
                .verifyLabelText();
    }
}