package demo.wrappers;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
// import java.util.List;
// import java.util.ArrayList;
// import org.openqa.selenium.WebDriver;
// import org.openqa.selenium.JavascriptExecutor;

public class Wrappers {
    // private WebDriver driver;
    // private WebDriverWait wait;

    // public Wrappers(WebDriver driver) {
    //     this.driver = driver;
    //     this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    // }
    /*
     * Write your selenium wrappers here
     */

    public static void click(WebDriver driver, By locator){
        WebElement element = driver.findElement(locator);
        element.click();
    }

     public static void sendKeys(WebDriver driver, By locator, String input) {
        WebElement element = driver.findElement(locator);
        element.clear();
        element.sendKeys(input);
        element.sendKeys(Keys.ENTER);
    }

    // public List<WebElement> getElements(By locator){
    //     wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(locator));
    //     return driver.findElements(locator);
    // }

    // public void scrollDown(){
    //     ((JavascriptExecutor) driver).executeScript("window.scrollBy(0, 500)");
    // }
}
