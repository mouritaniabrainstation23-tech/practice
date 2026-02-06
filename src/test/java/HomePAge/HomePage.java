package HomePAge;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

public class HomePage extends DriverManager{
    @Test(priority = 1)
    public void closeCookie() throws InterruptedException {
        WebElement cookieClose = driver.findElement(By.id("onetrust-accept-btn-handler"));
        cookieClose.click();
    }
    @Test(priority = 1)
    public void closeUnwantedPopup() throws InterruptedException {
        WebElement cookieClose = driver.findElement(By.xpath("//button[@class='geolocation-region-selector_close__XRF6A']//i[@class='icon-close']"));
        cookieClose.click();
    }


}
