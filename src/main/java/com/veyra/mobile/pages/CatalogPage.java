package com.veyra.mobile.pages;

import com.veyra.mobile.data.Product;
import com.veyra.mobile.utils.Prices;
import io.appium.java_client.AppiumBy;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.math.BigDecimal;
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
        scrollToText(product.title());
        // Title and image are siblings in the same card; the image is the tap target.
        By image = AppiumBy.xpath("//*[@resource-id='" + PKG + ":id/titleTV' and @text='"
                + product.title() + "']/../*[@resource-id='" + PKG + ":id/productIV']");
        tap(image);
        return new ProductDetailPage().waitUntilLoaded();
    }
}
