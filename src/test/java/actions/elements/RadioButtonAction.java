package actions.elements;

import actions.common.BasePage;
import interfaces.elements.RadioButtonPageInterface;
import org.openqa.selenium.WebDriver;

public class RadioButtonAction extends BasePage {
    private WebDriver driver;

    public RadioButtonAction(WebDriver driver) {
        this.driver = driver;
    }

    public void selectYesOption() {
        highlightElement(driver, RadioButtonPageInterface.YES);
        scrollIntoView(driver, RadioButtonPageInterface.YES);
        clickToElement(driver, RadioButtonPageInterface.YES);
    }

    public void selectImpressiveOption() {
        highlightElement(driver, RadioButtonPageInterface.IMPRESSIVE);
        scrollIntoView(driver, RadioButtonPageInterface.IMPRESSIVE);
        clickToElement(driver, RadioButtonPageInterface.IMPRESSIVE);
    }

    public String getResultText() {
        waitForElementIsVisible(driver, RadioButtonPageInterface.RESULT_VALUE);
        return getTextElement(driver, RadioButtonPageInterface.RESULT_VALUE);
    }
}
