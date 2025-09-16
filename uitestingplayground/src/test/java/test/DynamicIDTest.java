package test;

import org.junit.jupiter.api.Test;
import pages.MainPage;

import static com.codeborne.selenide.Selenide.open;

public class DynamicIDTest  {

    @Test
    void testClickDynamicIDButtons() {
        MainPage mainPage = open("http://uitestingplayground.com/", MainPage.class);

        mainPage.openDynamicIDPage()
                .clickButtonWithDynamicID();
    }
}