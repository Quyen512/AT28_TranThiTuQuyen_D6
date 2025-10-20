package actions.elements;

import actions.common.BasePage;
import interfaces.elements.CheckBoxPageInterface;
import org.openqa.selenium.WebDriver;

public class CheckBoxAction extends BasePage {
    WebDriver driver;

    public CheckBoxAction(WebDriver driver) {
        this.driver = driver;
    }

    // Mở rộng tất cả checkbox
    public void clickExpandAll() {
        clickToElement(driver, CheckBoxPageInterface.EXPAND_ALL);
    }

    // Thu gọn tất cả checkbox
    public void clickCollapseAll() {
        clickToElement(driver, CheckBoxPageInterface.COLLAPSE_ALL);
    }

    // Chọn node Desktop
    public void clickDesktopNode() {
        clickToElement(driver, CheckBoxPageInterface.DESKTOP_NODE);
    }

    // Chọn node Home
    public void clickHomeNode() {
        clickToElement(driver, CheckBoxPageInterface.HOME_NODE);
    }
}
