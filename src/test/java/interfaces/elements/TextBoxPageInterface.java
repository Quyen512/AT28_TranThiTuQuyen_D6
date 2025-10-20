package interfaces.elements;

import org.openqa.selenium.By;

public interface TextBoxPageInterface {

    By UserName = By.xpath("//*[@id=\"userName\"]");
    By Email = By.xpath("//*[@id=\"userEmail\"]");
    By Current = By.xpath("(//*[@id=\"currentAddress\"])[1]");
    By PermanentAddress= By.xpath("//*[@id=\"permanentAddress\"]");
    By Submit =By.xpath(" //*[@id=\"submit\"]");


}
