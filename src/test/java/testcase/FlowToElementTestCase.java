package testcase;

import actions.HomePageAction;
import actions.common.BaseTest;
import actions.elements.CheckBoxAction;
import actions.elements.MenuLeftAction;
import actions.elements.RadioButtonAction;
import actions.elements.TextBoxAction;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class FlowToElementTestCase extends BaseTest {
    WebDriver driver;

    @BeforeMethod
    public void init() {
        driver = getBrowserDriver("chrome", "https://demoqa.com/");
    }

    @Test
    public void flowToElement() throws InterruptedException {
        HomePageAction homePageAction = new HomePageAction(driver);
        homePageAction.clickOnMenu("Elements");
        MenuLeftAction menuLeftAction = new MenuLeftAction(driver);
        menuLeftAction.clickOnMenuLeft("Text Box");
        Thread.sleep(10000);
    }

    @Test
    public void DQ_TB_001_InputValidData() throws InterruptedException {
        HomePageAction homePageAction = new HomePageAction(driver);
        homePageAction.clickOnMenu("Elements");

        MenuLeftAction menuLeftAction = new MenuLeftAction(driver);
        menuLeftAction.clickOnMenuLeft("Text Box");

        TextBoxAction textBoxAction = new TextBoxAction(driver);
        textBoxAction.inputFullName("Nguyen Van A");
        textBoxAction.inputEmail("user@example.com");
        textBoxAction.inputCurrentAddress("12 Nguyen Trai, HN");
        textBoxAction.inputPermanentAddress("34 Le Loi, HCM");
        textBoxAction.clickSubmit();

        Thread.sleep(3000);
    }

    @Test
    public void DQ_TB_002_InputInvalidEmail() throws InterruptedException {
        HomePageAction homePageAction = new HomePageAction(driver);
        homePageAction.clickOnMenu("Elements");

        MenuLeftAction menuLeftAction = new MenuLeftAction(driver);
        menuLeftAction.clickOnMenuLeft("Text Box");

        TextBoxAction textBoxAction = new TextBoxAction(driver);
        textBoxAction.inputFullName("Nguyen Van A");
        textBoxAction.inputEmail("user@");
        textBoxAction.inputCurrentAddress("12 Nguyen Trai");
        textBoxAction.inputPermanentAddress("34 Le Loi");
        textBoxAction.clickSubmit();

        Thread.sleep(3000);
    }
    @Test
    public void DQ_CB_001_SelectDesktop() throws InterruptedException {
        // 1. Vào Elements > Check Box
        HomePageAction homePageAction = new HomePageAction(driver);
        homePageAction.clickOnMenu("Elements");

        MenuLeftAction menuLeftAction = new MenuLeftAction(driver);
        menuLeftAction.clickOnMenuLeft("Check Box");

        CheckBoxAction checkBoxAction = new CheckBoxAction(driver);
        checkBoxAction.clickExpandAll();
        checkBoxAction.clickDesktopNode();


        Thread.sleep(3000);
    }

    @Test
    public void DQ_CB_002_SelectHome() throws InterruptedException {
        // 1. Vào Elements > Check Box
        HomePageAction homePageAction = new HomePageAction(driver);
        homePageAction.clickOnMenu("Elements");

        MenuLeftAction menuLeftAction = new MenuLeftAction(driver);
        menuLeftAction.clickOnMenuLeft("Check Box");

        CheckBoxAction checkBoxAction = new CheckBoxAction(driver);
        checkBoxAction.clickExpandAll();
        checkBoxAction.clickHomeNode();

        Thread.sleep(3000);
    }
    @Test
    public void testSelectYesRadioButton() throws InterruptedException {
        HomePageAction homePage = new HomePageAction(driver);
        homePage.clickOnMenu("Elements");

        MenuLeftAction menuLeft = new MenuLeftAction(driver);
        menuLeft.clickOnMenuLeft("Radio Button");

        RadioButtonAction radioButton = new RadioButtonAction(driver);
        radioButton.selectYesOption();

        String actualResult = radioButton.getResultText();
        Assert.assertEquals(actualResult, "Yes", "Kết quả hiển thị không đúng!");

        Thread.sleep(2000);
    }
}
