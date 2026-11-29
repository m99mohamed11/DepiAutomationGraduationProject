import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import utils.WaitUtils;

import java.util.ArrayList;
import java.util.List;

public class InventoryPage extends BasePage {

    // Header & Menu
    private final By inventoryContainer = By.id("inventory_container");
    private final By cartLink = By.className("shopping_cart_link");
    private final By cartBadge = By.className("shopping_cart_badge");
    private final By sortDropdown = By.className("product_sort_container");

    private final By burgerMenuButton = By.id("react-burger-menu-btn");
    private final By closeMenuButton = By.id("react-burger-cross-btn");
    private final By menuWrap = By.className("bm-menu-wrap");

    private final By resetAppLink = By.id("reset_sidebar_link");
    private final By logoutLink = By.id("logout_sidebar_link");
    private final By aboutLink = By.id("about_sidebar_link");

    // Products
    private final By inventoryItems = By.className("inventory_item");
    private final By itemNames = By.className("inventory_item_name");
    private final By itemPrices = By.className("inventory_item_price");

    private final By itemImages =
            By.cssSelector(".inventory_item_img a");

    // Footer
    private final By footer = By.className("footer");
    private final By twitterLink = By.cssSelector(".social_twitter a");
    private final By facebookLink = By.cssSelector(".social_facebook a");
    private final By linkedinLink = By.cssSelector(".social_linkedin a");
    private final By footerCopy = By.className("footer_copy");

    public InventoryPage(WebDriver driver) {
        super(driver);
    }

    // =============================
    // Inventory Layout
    // =============================

    public boolean isInventoryDisplayed() {
        return !driver.findElements(inventoryContainer).isEmpty()
                && find(inventoryContainer).isDisplayed();
    }

    public int getProductsCount() {
        return driver.findElements(inventoryItems).size();
    }

    // =============================
    // Cart
    // =============================

    public boolean isCartBadgeDisplayed() {
        return !driver.findElements(cartBadge).isEmpty()
                && find(cartBadge).isDisplayed();
    }

    public int getCartBadgeCount() {

        if (!isCartBadgeDisplayed()) {
            return 0;
        }

        return Integer.parseInt(
                getText(cartBadge).trim()
        );
    }

    private String toSlug(String productName) {
        return productName.toLowerCase().replace(" ", "-");
    }

    public void addProductToCartByName(String productName) {

        By addButton =
                By.id("add-to-cart-" + toSlug(productName));

        click(addButton);
    }

    public void removeProductFromCartByName(String productName) {

        By removeButton =
                By.id("remove-" + toSlug(productName));

        click(removeButton);
    }

    public void openCart() {
        click(cartLink);
    }

    // =============================
    // Products
    // =============================

    public void clickProductTitle(String productName) {

        List<WebElement> titles =
                driver.findElements(itemNames);

        for (WebElement title : titles) {

            if (title.getText().trim().equals(productName)) {
                title.click();
                return;
            }
        }

        throw new RuntimeException(
                "Product title not found: " + productName);
    }

    public void clickProductImageByIndex(int index) {

        List<WebElement> images =
                driver.findElements(itemImages);

        WaitUtils.waitForVisibilityOfElement(
                driver,
                images.get(index));

        images.get(index).click();
    }

    // =============================
    // Sorting
    // =============================

    public void sortByVisibleText(String visibleText) {

        Select select =
                new Select(find(sortDropdown));

        select.selectByVisibleText(visibleText);
    }

    public List<String> getProductNames() {

        List<String> names = new ArrayList<>();

        for (WebElement element :
                driver.findElements(itemNames)) {

            names.add(element.getText().trim());
        }

        return names;
    }

    public List<Double> getProductPricesAsDouble() {

        List<Double> prices = new ArrayList<>();

        for (WebElement element :
                driver.findElements(itemPrices)) {

            String value =
                    element.getText()
                            .replace("$", "")
                            .trim();

            prices.add(Double.parseDouble(value));
        }

        return prices;
    }

    public List<String> getProductPriceTexts() {

        List<String> prices = new ArrayList<>();

        for (WebElement element :
                driver.findElements(itemPrices)) {

            prices.add(element.getText().trim());
        }

        return prices;
    }

    public List<String> getProductImageSrcs() {

        List<String> srcs = new ArrayList<>();

        List<WebElement> images =
                driver.findElements(
                        By.cssSelector(".inventory_item_img img"));

        for (WebElement image : images) {
            srcs.add(image.getAttribute("src"));
        }

        return srcs;
    }

    // =============================
    // Sidebar Menu
    // =============================

    public void openSidebarMenu() {
        WaitUtils.waitForClickable(driver, burgerMenuButton).click();
    }

    public void closeSidebarMenu() {
        WaitUtils.waitForClickable(driver, closeMenuButton).click();
    }

    public boolean isSidebarHidden() {

        String ariaHidden =
                find(menuWrap).getAttribute("aria-hidden");

        return "true".equals(ariaHidden);
    }

    public void clickResetAppState() {
        WaitUtils.waitForClickable(driver, resetAppLink).click();
    }

    public void clickLogout() {
        WaitUtils.waitForClickable(driver, logoutLink).click();
    }

    public void clickAbout() {
        WaitUtils.waitForClickable(driver, aboutLink).click();
    }

    // =============================
    // Footer
    // =============================

    public boolean isFooterDisplayed() {

        return !driver.findElements(footer).isEmpty()
                && find(footer).isDisplayed();
    }

    public boolean areSocialIconsDisplayed() {

        return find(twitterLink).isDisplayed()
                && find(facebookLink).isDisplayed()
                && find(linkedinLink).isDisplayed();
    }

    public String getFooterCopyrightText() {
        return getText(footerCopy).trim();
    }
}