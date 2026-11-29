import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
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

    public void refreshPage() {
        driver.navigate().refresh();
    }

    public void setViewportSize(int width, int height) {
        driver.manage().window().setSize(new Dimension(width, height));
    }

    public void resetViewportSize() {
        driver.manage().window().maximize();
    }

    void highlight(WebElement element) {
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].style.border='3px solid red'", element);
    }
}