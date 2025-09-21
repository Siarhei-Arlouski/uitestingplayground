package test;

import org.junit.jupiter.api.Test;
import pages.MainPage;

import static com.codeborne.selenide.Selenide.open;

public class TextInputTest {

    @Test
    void testButtonName() {
        MainPage mainPage = open("http://uitestingplayground.com/", MainPage.class);

        mainPage.openTextInputPage()
                .enterButtonName("TestName")
                .clickButton()
                .verifyButtonName();
    }
}
