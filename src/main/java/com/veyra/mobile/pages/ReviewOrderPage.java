package com.veyra.mobile.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class ReviewOrderPage extends BasePage {

    private static final By TITLE = id("enterShippingAddressTV");
    private static final By SHIP_TO_NAME = id("fullNameTV");
    private static final By PLACE_ORDER = id("paymentBtn");

    public ReviewOrderPage waitUntilLoaded() {
        visible(TITLE);
        return this;
    }

    public String shipToName() {
        scrollToId("fullNameTV");
        return textOf(SHIP_TO_NAME);
    }

    @Step("Place order")
    public CheckoutCompletePage placeOrder() {
        scrollToId("paymentBtn");
        tap(PLACE_ORDER);
        return new CheckoutCompletePage().waitUntilLoaded();
    }
}
