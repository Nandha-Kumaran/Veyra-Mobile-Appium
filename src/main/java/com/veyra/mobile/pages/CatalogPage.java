package com.veyra.mobile.pages;

import com.veyra.mobile.data.Product;
import com.veyra.mobile.utils.Prices;
import io.appium.java_client.AppiumBy;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;

import java.math.BigDecimal;
import java.time.Duration;
import java.util.List;
import java.util.Map;

/** The product grid shown when the app starts. */
public class CatalogPage extends BasePage {

    private static final By PRODUCT_LIST = id("productRV");
    private static final By PRODUCT_TITLES = id("titleTV");
    private static final By PRODUCT_PRICES = id("priceTV");

    public final HeaderBar header = new HeaderBar();

    @Step("Wait for the catalog to load")
    public CatalogPage waitUntilLoaded() {
        visible(PRODUCT_LIST);
        allVisible(PRODUCT_TITLES);
        return this;
    }

    public List<String> visibleTitles() {
        return allVisible(PRODUCT_TITLES).stream().map(WebElement::getText).toList();
    }

    public List<BigDecimal> visiblePrices() {
        return allVisible(PRODUCT_PRICES).stream().map(e -> Prices.parse(e.getText())).toList();
    }

    @Step("Open product \"{product.title}\"")
    public ProductDetailPage openProduct(Product product) {
        // Title and image are siblings in the same card; the image is the tap target.
        By image = AppiumBy.xpath("//*[@resource-id='" + PKG + ":id/titleTV' and @text='"
                + product.title() + "']/../*[@resource-id='" + PKG + ":id/productIV']");

        // Scroll in short steps so the whole card (image and title) ends up on screen.
        // A single long UiScrollable scroll can stop with the image clipped off the top.
        WebElement list = visible(PRODUCT_LIST);
        for (int step = 0; step < 12 && driver.findElements(image).isEmpty(); step++) {
            boolean canScrollMore = (Boolean) driver.executeScript("mobile: scrollGesture", Map.of(
                    "elementId", ((RemoteWebElement) list).getId(),
                    "direction", "down",
                    "percent", 0.25));
            if (!canScrollMore && driver.findElements(image).isEmpty()) {
                break;
            }
        }

        // After a scroll the list can still be settling, and the first tap only stops the fling.
        // Retry the tap a couple of times until the detail screen appears.
        ProductDetailPage detail = new ProductDetailPage();
        for (int attempt = 1; attempt <= 3; attempt++) {
            tap(image);
            if (detail.isLoaded(Duration.ofSeconds(5))) {
                return detail;
            }
        }
        return detail.waitUntilLoaded();
    }
}
