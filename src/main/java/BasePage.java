import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class BasePage {

    WebDriver driver;

    public BasePage(WebDriver driver) {
        this.driver = driver;
    }

    WebElement find(By locator) {
        return driver.findElement(locator);
    }

    void type(By locator, String text) {
        find(locator).sendKeys(text);
    }

    void click(By locator) {
        find(locator).click();
    }

    String getText(By locator) {
        WebElement element = find(locator);
        highlight(element);
        return element.getText();
    }

    String getAttribute(By locator, String attribute) {
        WebElement element = find(locator);
        highlight(element);
        return element.getAttribute(attribute);
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    public void goBack() {
        driver.navigate().back();
    }

    void highlight(WebElement element) {
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].style.border='3px solid red'", element);
    }
}