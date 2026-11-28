package com.veyra.mobile.pages;

import com.veyra.mobile.utils.Prices;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

import java.math.BigDecimal;

public class ProductDetailPage extends BasePage {

    private static final By TITLE = id("productTV");
    private static final By PRICE = id("priceTV");
    private static final By PLUS = id("plusIV");
    private static final By MINUS = id("minusIV");
    private static final By QUANTITY = id("noTV");
    private static final By ADD_TO_CART = id("cartBt");

    public final HeaderBar header = new HeaderBar();

    public ProductDetailPage waitUntilLoaded() {
        visible(TITLE);
        return this;
    }

    public boolean isLoaded(java.time.Duration timeout) {
        return isShown(TITLE, timeout);
    }

    public String title() {
        return textOf(TITLE);
    }

    public BigDecimal price() {
        return Prices.parse(textOf(PRICE));
    }

    public int quantity() {
        scrollToId("noTV");
        return Integer.parseInt(textOf(QUANTITY).trim());
    }

    @Step("Increase quantity by {times}")
    public ProductDetailPage increaseQuantity(int times) {
        scrollToId("plusIV");
        for (int i = 0; i < times; i++) {
            tap(PLUS);
        }
        return this;
    }

    @Step("Decrease quantity by {times}")
    public ProductDetailPage decreaseQuantity(int times) {
        scrollToId("minusIV");
        for (int i = 0; i < times; i++) {
            tap(MINUS);
        }
        return this;
    }

    public boolean isAddToCartEnabled() {
        scrollToId("cartBt");
        return driver.findElement(ADD_TO_CART).isEnabled();
    }

    @Step("Add to cart")
    public ProductDetailPage addToCart() {
        scrollToId("cartBt");
        tap(ADD_TO_CART);
        return this;
    }
}
