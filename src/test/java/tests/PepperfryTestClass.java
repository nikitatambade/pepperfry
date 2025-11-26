package tests;

import org.testng.annotations.*;
import base.BaseClass;
import pages.PepperfryPage;
import utils.ExcelReader;

public class PepperfryTestClass extends BaseClass {

    PepperfryPage pf;

    String excelPath = "C:\\Users\\nikud\\Downloads\\datapepper.xlsx";

    // ==============================================================
    // Before Method – Launch browser for every test
    // ==============================================================

    @BeforeMethod
    public void setUp() {
        launchBrowser();
        pf = new PepperfryPage(driver);
    }

    // ==============================================================
    // DataProvider: Excel Product List
    // ==============================================================

    @DataProvider(name = "ExcelProducts")
    public Object[][] getExcelProducts() {
        return ExcelReader.getExcelData(excelPath, "Sheet19");
    }

    @DataProvider(name = "ProductList")
    public Object[][] getProductList() {
        return new Object[][]{
            {"Alure Boucle Fabric 3 Seater Sofa In Dark Green Color"}
        };
    }

    // ==============================================================
    // TEST 1: Search → Open Product → Add to Cart
    // ==============================================================

    @Test(dataProvider = "ExcelProducts", priority = 0)
    public void searchAndAddToCart(String productName) throws Exception {

        pf.searchProduct(productName);
        pf.openProduct(productName);
        pf.addToCart();

        // Close product tab if opened separately
        if (driver.getWindowHandles().size() > 1) {
            driver.close();
            for (String win : driver.getWindowHandles()) {
                driver.switchTo().window(win);
            }
        }
    }

    // ==============================================================
    // TEST 2: Checkout Summary & Validation
    // ==============================================================

    @Test(dataProvider = "ProductList", priority = 1)
    public void verifyCheckoutProcess(String productName) throws Exception {

        pf.searchProduct(productName);

        pf.openProduct(productName);

        pf.addToCart();

        pf.openCart();

        assert pf.isCheckoutSummaryVisible() : "Checkout Summary NOT Visible!";
        assert pf.isAddAddressVisible() : "Delivery Address NOT Visible!";
        assert pf.isPaymentOptionsVisible() : "Payment Options NOT Visible!";

        System.out.println("Checkout Page Loaded Successfully: " + productName);
    }

    // ==============================================================
    // TEST 3: Prevent Checkout with EMPTY CART
    // ==============================================================

    @Test(priority = 2)
    public void verifyEmptyCartCheckout() throws Exception {

        driver.get("https://www.pepperfry.com/checkout/cart");

        assert pf.cannotCheckoutEmptyCart() :
                "User was able to checkout with EMPTY CART!";

        System.out.println("Empty Cart Checkout Blocked Successfully.");
    }

    // ==============================================================
    // TEST 4: Product – Rating & Reviews Visibility
    // ==============================================================

    @Test(dataProvider = "ExcelProducts", priority = 3)
    public void verifyRatingAndReviews(String productName) throws Exception {

        pf.searchProduct(productName);
        pf.openProduct(productName);

        assert pf.isRatingVisible() : "Rating NOT Visible!";
        assert pf.isReviewsVisible() : "Reviews NOT Visible!";

        pf.addToCart();
    }

    // ==============================================================
    // TEST 5: Product Detail Verification (Title, Price, Image, Description)
    // ==============================================================

    @Test(dataProvider = "ProductList", priority = 4)
    public void verifyProductDetails(String productName) throws Exception {

        pf.searchProduct(productName);
        pf.openProduct(productName);

        assert pf.isProductTitleVisible() : "Product Title NOT Visible!";
        assert pf.isProductImageVisible() : "Product Image NOT Visible!";
        assert pf.isProductPriceVisible() : "Product Price NOT Visible!";
        assert pf.isProductDescriptionVisible() : "Product Description NOT Visible!";

        System.out.println("All Product Details Verified Successfully.");
    }

    // ==============================================================
    // After Method – Quit Browser
    // ==============================================================

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
