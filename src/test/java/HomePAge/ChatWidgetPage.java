package HomePAge;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

public class ChatWidgetPage extends HomePage{

    @Test(priority = 1)
    public void titleCheck() {

        String title = "Gymshark Official Store - Gym Clothes & Workout Clothes";
        String actualTitle = driver.getTitle();
        if (actualTitle.equals(title)) {
            System.out.println("Page title verification PASSED: " + actualTitle);
        } else {
            System.out.println("Page title verification FAILED. Expected: " + title + ", Actual: " + actualTitle);
        }
    }

}


