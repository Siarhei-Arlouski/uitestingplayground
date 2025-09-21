package pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.$x;

public class MainPage {
    private final SelenideElement dynamicIDButton = $x("//a[@href='/dynamicid']");
    private final SelenideElement classAttributeButton = $x("//a[@href='/classattr']");
    private final SelenideElement hiddenLayersButton = $x("//a[@href='/hiddenlayers']");
    private final SelenideElement loadDelayButton = $x("//a[@href='/loaddelay']");
    private final SelenideElement ajaxDataButton = $x("//a[@href='/ajax']");
    private final SelenideElement clientSideDelayButton = $x("//a[@href='/clientdelay']");
    private final SelenideElement clickButton = $x("//a[@href='/click']");
    private final SelenideElement textInputButton = $x("//a[@href='/textinput']");

    public DynamicIDPage openDynamicIDPage(){
        dynamicIDButton.click();
        return new DynamicIDPage();
    }

    public ClassAttributePage openClassAttributePage() {
        classAttributeButton.click();
        return new ClassAttributePage();
    }

    public HiddenLayersPage openHiddenLayersPage() {
        hiddenLayersButton.click();
        return new HiddenLayersPage();
    }

    public LoadDelayPage openLoadDelayPage() {
        loadDelayButton.click();
        return new LoadDelayPage();
    }

    public AjaxDataPage openAjaxDataPage() {
        ajaxDataButton.click();
        return new AjaxDataPage();
    }

    public ClientSideDelayPage openClientSideDelayPage() {
        clientSideDelayButton.click();
        return new ClientSideDelayPage();
    }

    public ClickPage openClickPage() {
        clickButton.click();
        return new ClickPage();
    }

    public TextInputPage openTextInputPage() {
        textInputButton.click();
        return new TextInputPage();
    }
}