package test;

import org.junit.jupiter.api.Test;
import pages.MainPage;

import static com.codeborne.selenide.Selenide.open;

public class ClickTest {

    @Test
    void testClickButton() {
        MainPage mainPage = open("http://uitestingplayground.com/", MainPage.class);

        mainPage.openClickPage()
                .clickButtonThatIgnoresClickEvent()
                .verifyButtonBecameGreen();
    }
}