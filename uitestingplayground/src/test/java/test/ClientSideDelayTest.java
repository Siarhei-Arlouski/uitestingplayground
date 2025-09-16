package test;

import org.junit.jupiter.api.Test;
import pages.MainPage;

import static com.codeborne.selenide.Selenide.open;

public class ClientSideDelayTest {

    @Test
    void testValidationLabelText() {
        MainPage mainPage = open("http://uitestingplayground.com/", MainPage.class);

        mainPage.openClientSideDelayPage()
                .clickClientSideLogicButton()
                .clickLabel();
    }
}
