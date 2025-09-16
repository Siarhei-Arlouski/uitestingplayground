package test;

import org.junit.jupiter.api.Test;
import pages.MainPage;

import static com.codeborne.selenide.Selenide.open;

public class HiddenLayersTest {

    @Test
    void testClickGreenButton() {
        MainPage mainPage = open("http://uitestingplayground.com/", MainPage.class);

        mainPage.openHiddenLayersPage()
                .clickGreenButton()
                .verifyGreenButtonCannotBeClicked();
    }
}
