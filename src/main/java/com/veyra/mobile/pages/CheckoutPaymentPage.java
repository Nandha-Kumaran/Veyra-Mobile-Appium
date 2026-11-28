package com.veyra.mobile.pages;

import com.veyra.mobile.data.PaymentCard;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class CheckoutPaymentPage extends BasePage {

    private static final By CARD_HOLDER = id("nameET");
    private static final By REVIEW_ORDER = id("paymentBtn");

    public CheckoutPaymentPage waitUntilLoaded() {
        visible(CARD_HOLDER);
        return this;
    }

    @Step("Enter payment card ending {card.number}")
    public CheckoutPaymentPage enterCard(PaymentCard card) {
        fill("nameET", card.holder());
        fill("cardNumberET", card.number());
        fill("expirationDateET", card.expiry());
        fill("securityCodeET", card.securityCode());
        hideKeyboard();
        return this;
    }

    private void fill(String resourceId, String value) {
        scrollToId(resourceId);
        type(id(resourceId), value);
    }

    @Step("Review order")
    public ReviewOrderPage reviewOrder() {
        scrollToId("paymentBtn");
        tap(REVIEW_ORDER);
        return new ReviewOrderPage().waitUntilLoaded();
    }
}
