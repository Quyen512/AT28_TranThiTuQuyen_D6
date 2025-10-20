package actions.elements;

import actions.common.BasePage;
import interfaces.elements.TextBoxPageInterface;
import org.openqa.selenium.WebDriver;

public class TextBoxAction extends BasePage {
    private WebDriver driver;

    public TextBoxAction(WebDriver driver) {
        this.driver = driver;
    }

    public void inputFullName(String name) {
        highlightElement(driver, TextBoxPageInterface.UserName.toString());
        scrollIntoView(driver, TextBoxPageInterface.UserName.toString());
        enterTextToElement(driver, TextBoxPageInterface.UserName.toString(), name);
    }

    public void inputEmail(String email) {
        highlightElement(driver, TextBoxPageInterface.Email.toString());
        scrollIntoView(driver, TextBoxPageInterface.Email.toString());
        enterTextToElement(driver, TextBoxPageInterface.Email.toString(), email);
    }

    public void inputCurrentAddress(String address) {
        highlightElement(driver, TextBoxPageInterface.Current.toString());
        scrollIntoView(driver, TextBoxPageInterface.Current.toString());
        enterTextToElement(driver, TextBoxPageInterface.Current.toString(), address);
    }

    public void inputPermanentAddress(String address) {
        highlightElement(driver, TextBoxPageInterface.PermanentAddress.toString());
        scrollIntoView(driver, TextBoxPageInterface.PermanentAddress.toString());
        enterTextToElement(driver, TextBoxPageInterface.PermanentAddress.toString(), address);
    }

    public void clickSubmit() {
        highlightElement(driver, TextBoxPageInterface.Submit.toString());
        scrollIntoView(driver, TextBoxPageInterface.Submit.toString());
        clickToElement(driver, TextBoxPageInterface.Submit);
    }
}
