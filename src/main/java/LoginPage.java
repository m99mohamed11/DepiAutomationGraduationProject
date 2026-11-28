import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {

    private By userNameLocator = By.id("user-name");
    private By passwordLocator = By.id("password");
    private By loginButtonLocator = By.id("login-button");
    private By errorMessageLocator = By.cssSelector("h3[data-test='error']");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    // Actions
    public void typeUsername(String username) {
        type(userNameLocator, username);
    }

    public void typePassword(String password) {
        type(passwordLocator, password);
    }

    public void clickLogin() {
        click(loginButtonLocator);
    }

    public void login(String username, String password) {
        typeUsername(username);
        typePassword(password);
        clickLogin();
    }

    public void pressEnter() {
        find(passwordLocator).sendKeys(Keys.ENTER);
    }

    // Getters
    public String getErrorMessage() {
        return getText(errorMessageLocator);
    }

    public String getPasswordFieldType() {
        return getAttribute(passwordLocator, "type");
    }

    public String getUsernamePlaceholder() {
        return getAttribute(userNameLocator, "placeholder");
    }

    public String getPasswordPlaceholder() {
        return getAttribute(passwordLocator, "placeholder");
    }
}