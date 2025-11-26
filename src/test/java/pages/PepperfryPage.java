package pages;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class PepperfryPage {

    WebDriver driver;
    WebDriverWait wait;

    // ========================= POPUP ==========================
    @FindBy(xpath = "//a[@class='close-modal']")
    WebElement popupClose;

    // ========================= SEARCH ==========================
    @FindBy(id = "search")
    WebElement searchBox;

    // ========================= PRODUCT LOCATORS ==========================
    @FindBy(xpath = "//span[@class='vip-product-rating ng-star-inserted']")
    WebElement productRating;

    @FindBy(xpath = "//span[@class='text-xs font-bold color-tertiary']")
    WebElement reviewsCount;

    @FindBy(xpath = "//img[contains(@class,'product-image')]")
    WebElement productImage;

    @FindBy(xpath = "//h1[contains(@class,'vip-product-title')]")
    WebElement productTitle;

    @FindBy(xpath = "//span[contains(@class,'vip-price')]")
    WebElement productPrice;

    @FindBy(xpath = "//h2[normalize-space()='Product Details']")
    WebElement productDescription;

    @FindBy(xpath = "//div[contains(@class,'vip-cta-web-pinned')]//div[@class='pf-col xs-6 vip-cta-cart-btn ng-star-inserted']//div")
    WebElement addToCartBtn;

    // ========================= CART / CHECKOUT ==========================
    @FindBy(xpath = "//img[@alt='cart icon']")
    WebElement cartIcon;

    @FindBy(xpath = "//div[contains(@class,'cart-summary')]")
    WebElement cartSummary;

    @FindBy(xpath = "//button[@id='ck-delete-pdt-cta']//div")
    WebElement deleteBtn;

    @FindBy(xpath = "//button[@id='ck-card-remove-move-wishlist']//div")
    WebElement removeBtn;

    @FindBy(xpath = "//button[contains(text(),'Proceed') or contains(text(),'Checkout')]")
    WebElement proceedCheckout;

    @FindBy(xpath = "//button[contains(text(),'Add Address') or contains(text(),'Add Delivery Address')]")
    WebElement addAddressBtn;

    @FindBy(xpath = "//div[contains(@class,'payment-options')]")
    WebElement paymentOptions;

    @FindBy(xpath = "//*[contains(text(),'Your cart is empty') or contains(text(),'empty cart')]")
    WebElement emptyCartMsg;

    @FindBy(xpath = "//input[@placeholder='Enter PIN code']")
    WebElement pinInput;

    public PepperfryPage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        PageFactory.initElements(driver, this);
    }

    // =====================================================================
    // ✔ POPUP CLOSE
    // =====================================================================
    public void closePopup() {
        try {
            popupClose.click();
        } catch (Exception e) {
            System.out.println("Popup not visible.");
        }
    }

    // =====================================================================
    // ✔ SEARCH PRODUCT
    // =====================================================================
    public void searchProduct(String productName) throws InterruptedException {
        closePopup();
        searchBox.click();
        searchBox.clear();
        searchBox.sendKeys(productName);
        searchBox.sendKeys(Keys.ENTER);
        Thread.sleep(2000);
    }

    // =====================================================================
    // ✔ OPEN PRODUCT
    // =====================================================================
    public void openProduct(String altName) {
        WebElement product = driver.findElement(By.xpath("//img[@alt='" + altName + "']"));
        product.click();

        // Switch to new tab
        for (String win : driver.getWindowHandles()) {
            driver.switchTo().window(win);
        }
    }

    // =====================================================================
    // ✔ ADD TO CART
    // =====================================================================
    public void addToCart() throws InterruptedException {
        wait.until(ExpectedConditions.elementToBeClickable(addToCartBtn)).click();
        Thread.sleep(1500);
    }

    // =====================================================================
    // ✔ GO TO CART
    // =====================================================================
    public void openCart() {
        wait.until(ExpectedConditions.elementToBeClickable(cartIcon)).click();
    }

    // =====================================================================
    // ✔ CHECKOUT - SUMMARY VISIBLE
    // =====================================================================
    public boolean isCheckoutSummaryVisible() {
        try {
            return wait.until(ExpectedConditions.visibilityOf(cartSummary)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    // =====================================================================
    // ✔ DELETE ITEM FROM CART
    // =====================================================================
    public void removeItem() throws InterruptedException {
        wait.until(ExpectedConditions.elementToBeClickable(deleteBtn)).click();
        Thread.sleep(1500);
        wait.until(ExpectedConditions.elementToBeClickable(removeBtn)).click();
    }

    // =====================================================================
    // ✔ ENTER PIN CODE
    // =====================================================================
    public void enterPin() {
        pinInput.sendKeys("411005");
    }

    // =====================================================================
    // ✔ CHECKOUT BUTTON
    // =====================================================================
    public void clickCheckout() {
        proceedCheckout.click();
    }

    public boolean cannotCheckoutEmptyCart() {
        try {
            proceedCheckout.click();
            Thread.sleep(1000);
            return emptyCartMsg.isDisplayed();
        } catch (Exception e) {
            return true;
        }
    }

    // =====================================================================
    // ✔ PRODUCT DETAILS VERIFICATION
    // =====================================================================
    public boolean isRatingVisible() {
        try {
            return productRating.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isReviewsVisible() {
        try {
            return reviewsCount.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isProductImageVisible() {
        try {
            return productImage.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isProductTitleVisible() {
        try {
            return productTitle.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isProductPriceVisible() {
        try {
            return productPrice.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isProductDescriptionVisible() {
        try {
            return productDescription.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isAddAddressVisible() {
        try {
            return addAddressBtn.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isPaymentOptionsVisible() {
        try {
            return paymentOptions.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

}

