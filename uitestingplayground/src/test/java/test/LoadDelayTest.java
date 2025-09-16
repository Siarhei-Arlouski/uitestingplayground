package test;

import org.junit.jupiter.api.Test;
import pages.MainPage;

import static com.codeborne.selenide.Selenide.open;

public class LoadDelayTest {

    @Test
    void testButtonVisibleAfterLoad() {
        MainPage mainPage = open("http://uitestingplayground.com/", MainPage.class);

        mainPage.openLoadDelayPage()
                .verifyButtonVisibleAfterLoad();
    }
}
