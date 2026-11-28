package com.veyra.mobile.pages;

import com.veyra.mobile.data.Product;
import com.veyra.mobile.utils.Prices;
import io.appium.java_client.AppiumBy;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.math.BigDecimal;
import java.time.Duration;
import java.util.List;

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
        // UiScrollable hands back the list itself when the text is never found, so confirm
        // the product's title really is on screen before looking for its image.
        scrollToText("productRV", product.title());
        visible(AppiumBy.xpath("//*[@resource-id='" + PKG + ":id/titleTV' and @text='" + product.title() + "']"));
        // Title and image are siblings in the same card; the image is the tap target.
        By image = AppiumBy.xpath("//*[@resource-id='" + PKG + ":id/titleTV' and @text='"
                + product.title() + "']/../*[@resource-id='" + PKG + ":id/productIV']");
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
