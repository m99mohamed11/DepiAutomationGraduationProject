import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class LoginTest extends BaseTest {

    String INVENTORY_URL = "https://www.saucedemo.com/inventory.html";
    String INVALID_CREDENTIALS_MSG =
            "Epic sadface: Username and password do not match any user in this service";
    String PASSWORD = "secret_sauce";

    LoginPage login;

    @BeforeMethod
    public void initPage() {
        login = new LoginPage(driver);
    }

    @DataProvider(name = "validUsers")
    public Object[][] validUsers() {
        return new Object[][] {
                {"TC-Login-01", "standard_user"},
                {"TC-Login-09", "problem_user"},
                {"TC-Login-11", "error_user"},
                {"TC-Login-12", "visual_user"}
        };
    }

    @Test(description = "TC-Login-01 - Verify login with valid credentials | "
            + "TC-Login-09 - Verify login with problem_user | "
            + "TC-Login-11 - Verify login with error_user | "
            + "TC-Login-12 - Verify login with visual_user",
            dataProvider = "validUsers")
    public void loginWithValidUsers(String tcId, String user) {
        login.login(user, PASSWORD);
        Assert.assertEquals(login.getCurrentUrl(), INVENTORY_URL);
    }

    @DataProvider(name = "invalidCredentials")
    public Object[][] invalidCredentials() {
        return new Object[][] {
                {"TC-Login-02", "wrong_user", PASSWORD},
                {"TC-Login-03", "standard_user", "wrong_sauce"},
                {"TC-Login-04", "wrong_user", "wrong_sauce"},
                {"TC-Login-21", "STANDARD_USERS", "SECRET_SAUCE"},
                {"TC-Login-24", "' OR '1'='1", "' OR '1'='1"}
        };
    }

    @Test(description = "TC-Login-02 - Verify login with invalid username and valid password | "
            + "TC-Login-03 - Verify login with valid username and invalid password | "
            + "TC-Login-04 - Verify login with invalid credential | "
            + "TC-Login-21 - Verify that Username and password are case-sensitive | "
            + "TC-Login-24 - Verify that the login form safely handles SQL injection payloads "
            + "and special characters without exposing system errors",
            dataProvider = "invalidCredentials")
    public void loginWithInvalidCredentials(String tcId, String user, String pass) {
        login.login(user, pass);
        Assert.assertEquals(login.getErrorMessage(), INVALID_CREDENTIALS_MSG);
    }

    @Test(description = "TC-Login-05 - Verify login with locked out user")
    public void lockedOutUser() {
        login.login("locked_out_user", PASSWORD);
        Assert.assertEquals(login.getErrorMessage(),
                "Epic sadface: Sorry, this user has been locked out.");
    }

    @Test(description = "TC-Login-06 - Verify that the password is masked")
    public void passwordIsMasked() {
        login.typePassword(PASSWORD);
        Assert.assertEquals(login.getPasswordFieldType(), "password");
    }

    @Test(description = "TC-Login-07 - Verify that placeholder texts Username and Password are clearly visible")
    public void placeholdersAreVisible() {
        SoftAssert soft = new SoftAssert();
        soft.assertEquals(login.getUsernamePlaceholder(), "Username");
        soft.assertEquals(login.getPasswordPlaceholder(), "Password");
        soft.assertAll();
    }

    @Test(description = "TC-Login-08 - Verify login with empty field")
    public void emptyFields() {
        login.clickLogin();
        Assert.assertEquals(login.getErrorMessage(),
                "you must enter username and password");
    }

    @Test(description = "TC-Login-22 - Verify that the user cannot navigate back to the login page "
            + "using the browser back arrow after a successful login")
    public void backButtonAfterLogin() {
        login.login("standard_user", PASSWORD);
        login.goBack();
        Assert.assertEquals(login.getCurrentUrl(), INVENTORY_URL);
    }

    @Test(description = "TC-Login-25 - Verify login by pressing the Enter key")
    public void loginWithEnterKey() {
        login.typeUsername("standard_user");
        login.typePassword(PASSWORD);
        login.pressEnter();
        Assert.assertEquals(login.getCurrentUrl(), INVENTORY_URL);
    }
}