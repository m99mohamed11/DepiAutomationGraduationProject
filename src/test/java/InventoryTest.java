import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import utils.TestConstants;
import dataProviders.InventoryDataProvider;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class InventoryTest extends BaseTest {

    private InventoryPage inventoryPage;

    @BeforeMethod
    public void loginToInventory() {
        login.login(TestConstants.VALID_USER, TestConstants.VALID_PASS);
        inventoryPage = new InventoryPage(driver);
    }


    private void loginAsUser(String username) {
        driver.navigate().to(TestConstants.BASE_URL);
        login.login(username, TestConstants.VALID_PASS);
    }

    private <T extends Comparable<? super T>> void assertSortedOrder(
            List<T> actual, boolean descending, String tcId) {
        List<T> expected = new ArrayList<>(actual);
        if (descending) {
            expected.sort(Collections.reverseOrder());
        } else {
            Collections.sort(expected);
        }
        Assert.assertEquals(actual, expected, "Sorting mismatch in " + tcId);
    }


    @Test(priority = 1,
            description = "TC_INV_001 - Verify Inventory page layout is displayed correctly and contains 6 products")
    @Severity(SeverityLevel.CRITICAL)
    public void verifyInventoryLayoutAndProductsCount() {
        Assert.assertTrue(inventoryPage.isInventoryDisplayed());
        Assert.assertEquals(inventoryPage.getProductsCount(), TestConstants.EXPECTED_PRODUCTS_COUNT);
    }

    @Test(priority = 2,
            description = "TC_INV_002 - Verify user can add Sauce Labs Backpack to cart and cart badge updates to 1")
    @Severity(SeverityLevel.CRITICAL)
    public void addBackpackToCart() {
        inventoryPage.addProductToCartByName(TestConstants.BACKPACK_NAME);
        Assert.assertEquals(inventoryPage.getCartBadgeCount(), 1);
    }

    @Test(priority = 3,
            description = "TC_INV_003 - Verify user can remove Sauce Labs Backpack from cart and cart badge becomes 0")
    @Severity(SeverityLevel.NORMAL)
    public void removeBackpackFromCart() {
        inventoryPage.addProductToCartByName(TestConstants.BACKPACK_NAME);
        Assert.assertEquals(inventoryPage.getCartBadgeCount(), 1);

        inventoryPage.removeProductFromCartByName(TestConstants.BACKPACK_NAME);
        Assert.assertEquals(inventoryPage.getCartBadgeCount(), 0);
    }

    @Test(priority = 4,
            dataProvider = "sortOptions",
            dataProviderClass = InventoryDataProvider.class,
            description = "TC_INV_004 / 046 / 005 / 047 - Verify product sorting options")
    @Severity(SeverityLevel.NORMAL)
    public void verifyProductSorting(String tcId, String sortOption) {
        inventoryPage.sortByVisibleText(sortOption);

        switch (sortOption) {
            case "Name (A to Z)":
                assertSortedOrder(inventoryPage.getProductNames(), false, tcId);
                break;
            case "Name (Z to A)":
                assertSortedOrder(inventoryPage.getProductNames(), true, tcId);
                break;
            case "Price (low to high)":
                assertSortedOrder(inventoryPage.getProductPricesAsDouble(), false, tcId);
                break;
            case "Price (high to low)":
                assertSortedOrder(inventoryPage.getProductPricesAsDouble(), true, tcId);
                break;
            default:
                Assert.fail("Unsupported sort option: " + sortOption);
        }
    }

    @Test(priority = 5,
            description = "TC_INV_006 - Verify clicking a product title opens the product details page")
    @Severity(SeverityLevel.NORMAL)
    public void openProductDetailsByTitle() {
        inventoryPage.clickProductTitle(TestConstants.BACKPACK_NAME);
        Assert.assertTrue(inventoryPage.getCurrentUrl().contains("inventory-item.html"));
    }

    @Test(priority = 6,
            description = "TC_INV_007 - Verify clicking a product image opens the product details page")
    @Severity(SeverityLevel.MINOR)
    public void openProductDetailsByImage() {
        inventoryPage.clickProductImageByIndex(0);
        Assert.assertTrue(inventoryPage.getCurrentUrl().contains("inventory-item.html"));
    }

    @Test(priority = 7,
            description = "TC_INV_008 - Verify clicking the cart icon navigates to the cart page")
    @Severity(SeverityLevel.CRITICAL)
    public void navigateToCartPage() {
        inventoryPage.openCart();
        Assert.assertTrue(inventoryPage.getCurrentUrl().contains("cart.html"));
    }

    @Test(priority = 8,
            description = "TC_INV_038 - Verify cart items remain in the cart after browser refresh")
    @Severity(SeverityLevel.NORMAL)
    public void cartItemsPersistAfterRefresh() {
        inventoryPage.addProductToCartByName(TestConstants.BACKPACK_NAME);
        inventoryPage.refreshPage();
        Assert.assertEquals(inventoryPage.getCartBadgeCount(), 1);
    }

    @Test(priority = 9,
            description = "TC_INV_039 - Verify all product prices are displayed in valid dollar currency format ($X.XX)")
    @Severity(SeverityLevel.MINOR)
    public void verifyPriceFormat() {
        List<String> prices = inventoryPage.getProductPriceTexts();
        Assert.assertFalse(prices.isEmpty());
        for (String price : prices) {
            Assert.assertTrue(price.matches("\\$\\d+\\.\\d{2}"), "Invalid price format: " + price);
        }
    }

    @Test(priority = 10,
            description = "TC_INV_040 - Verify adding multiple products updates the cart badge count correctly")
    @Severity(SeverityLevel.NORMAL)
    public void addMultipleProductsUpdatesBadge() {
        inventoryPage.addProductToCartByName("Sauce Labs Backpack");
        inventoryPage.addProductToCartByName("Sauce Labs Bike Light");
        Assert.assertEquals(inventoryPage.getCartBadgeCount(), 2);
    }

    // --- Sidebar & Navigation ---

    @Test(priority = 11,
            description = "TC_INV_009 - Verify the sidebar menu can be opened and closed successfully")
    @Severity(SeverityLevel.NORMAL)
    public void openAndCloseSidebarMenu() {
        inventoryPage.openSidebarMenu();
        Assert.assertFalse(inventoryPage.isSidebarHidden());

        inventoryPage.closeSidebarMenu();
        Assert.assertTrue(inventoryPage.isSidebarHidden());
    }

    @Test(priority = 12,
            description = "TC_INV_010 - Verify Reset App State clears all items from the cart")
    @Severity(SeverityLevel.NORMAL)
    public void resetAppStateClearsCart() {
        inventoryPage.addProductToCartByName(TestConstants.BACKPACK_NAME);
        Assert.assertEquals(inventoryPage.getCartBadgeCount(), 1);

        inventoryPage.openSidebarMenu();
        inventoryPage.clickResetAppState();
        Assert.assertEquals(inventoryPage.getCartBadgeCount(), 0);
    }

    @Test(priority = 13,
            description = "TC_INV_041 - Verify logout redirects user to the login page and browser Back button cannot restore the session")
    @Severity(SeverityLevel.CRITICAL)
    public void logoutAndPreventBackNavigation() {
        inventoryPage.openSidebarMenu();
        inventoryPage.clickLogout();
        Assert.assertEquals(inventoryPage.getCurrentUrl(), TestConstants.BASE_URL);

        inventoryPage.goBack();
        Assert.assertNotEquals(inventoryPage.getCurrentUrl(), TestConstants.INVENTORY_URL);
    }

    @Test(priority = 14,
            description = "TC_INV_042 - Verify the About sidebar link redirects to Sauce Labs website")
    @Severity(SeverityLevel.MINOR)
    public void aboutLinkRedirectsToSauceLabs() {
        inventoryPage.openSidebarMenu();
        inventoryPage.clickAbout();
        Assert.assertTrue(inventoryPage.getCurrentUrl().contains(TestConstants.ABOUT_URL_PART));
    }


    @Test(priority = 15,
            description = "TC_INV_105 - Verify footer section is displayed on the Inventory page")
    @Severity(SeverityLevel.MINOR)
    public void verifyFooterDisplayed() {
        Assert.assertTrue(inventoryPage.isFooterDisplayed());
    }

    @Test(priority = 17,
            description = "TC_INV_112 - Verify footer copyright text matches the expected text")
    @Severity(SeverityLevel.MINOR)
    public void verifyFooterCopyrightText() {
        Assert.assertEquals(inventoryPage.getFooterCopyrightText(), TestConstants.EXPECTED_FOOTER_COPYRIGHT);
    }

    @Test(priority = 18,
            description = "TC_INV_042 (Problem User) - Verify sidebar menu opens and closes correctly for problem_user")
    @Severity(SeverityLevel.NORMAL)
    public void sidebarForProblemUser() {
        loginAsUser(TestConstants.PROBLEM_USER);
        InventoryPage problemInventory = new InventoryPage(driver);

        problemInventory.openSidebarMenu();
        Assert.assertFalse(problemInventory.isSidebarHidden());
        problemInventory.closeSidebarMenu();
        Assert.assertTrue(problemInventory.isSidebarHidden());
    }

    @Test(priority = 19,
            description = "TC_INV_023 - Verify product images for problem_user")
    @Severity(SeverityLevel.NORMAL)
    public void verifyProductImagesForProblemUser() {
        loginAsUser(TestConstants.PROBLEM_USER);
        InventoryPage problemInventory = new InventoryPage(driver);

        List<String> srcs = problemInventory.getProductImageSrcs();
        Assert.assertEquals(srcs.size(), TestConstants.EXPECTED_PRODUCTS_COUNT);
        long distinctCount = srcs.stream().distinct().count();
        Assert.assertEquals(distinctCount, 1);
    }

    @Test(priority = 20,
            description = "TC_INV_043 - Verify Inventory page loads for performance_glitch_user")
    @Severity(SeverityLevel.NORMAL)
    public void verifyInventoryLoadsForPerformanceGlitchUser() {
        loginAsUser(TestConstants.PERFORMANCE_USER);
        InventoryPage perfInventory = new InventoryPage(driver);

        Assert.assertTrue(perfInventory.isInventoryDisplayed());
        Assert.assertEquals(perfInventory.getProductsCount(), TestConstants.EXPECTED_PRODUCTS_COUNT);
    }

    @Test(priority = 21,
            dataProvider = "multiUserInventoryChecks",
            dataProviderClass = InventoryDataProvider.class,
            description = "TC_INV_063 & TC_INV_102 - Verify Inventory page loads and displays 6 products for error_user and visual_user")
    @Severity(SeverityLevel.NORMAL)
    public void verifyInventoryForSpecialUsers(String tcId, String username) {
        loginAsUser(username);
        InventoryPage userInventory = new InventoryPage(driver);

        Assert.assertTrue(userInventory.isInventoryDisplayed(), "Failed in " + tcId);
        Assert.assertEquals(userInventory.getProductsCount(), TestConstants.EXPECTED_PRODUCTS_COUNT, "Failed in " + tcId);
    }

    @Test(priority = 22,
            description = "TC_INV_018 - Verify Inventory page layout in mobile viewport (375x667)")
    @Severity(SeverityLevel.NORMAL)
    public void verifyMobileViewport375x667() {
        inventoryPage.setViewportSize(375, 667);
        Assert.assertTrue(inventoryPage.isInventoryDisplayed());
        Assert.assertEquals(inventoryPage.getProductsCount(), TestConstants.EXPECTED_PRODUCTS_COUNT);
    }


    @Test(priority = 24,
            description = "TC_INV_102 - Verify mobile layout displays correctly for visual_user with all products visible")
    @Severity(SeverityLevel.NORMAL)
    public void verifyMobileLayoutForVisualUser() {
        inventoryPage.setViewportSize(375, 667);
        loginAsUser(TestConstants.VISUAL_USER);
        InventoryPage visualInventory = new InventoryPage(driver);

        Assert.assertTrue(visualInventory.isInventoryDisplayed());
        Assert.assertEquals(visualInventory.getProductsCount(), TestConstants.EXPECTED_PRODUCTS_COUNT);
    }
}