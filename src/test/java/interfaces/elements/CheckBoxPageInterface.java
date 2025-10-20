package interfaces.elements;

import org.openqa.selenium.By;

public interface CheckBoxPageInterface {
    By EXPAND_ALL = By.xpath("//button[@title='Expand all']");
    By COLLAPSE_ALL = By.xpath("//button[@title='Collapse all']");

    By DESKTOP_NODE = By.xpath("//label[@for='tree-node-desktop']");
    By HOME_NODE = By.xpath("//label[@for='tree-node-home']");

}