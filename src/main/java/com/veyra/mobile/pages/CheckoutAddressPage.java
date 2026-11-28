package com.veyra.mobile.pages;

import com.veyra.mobile.data.Address;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class CheckoutAddressPage extends BasePage {

    private static final By FULL_NAME = id("fullNameET");
    private static final By FULL_NAME_ERROR = id("fullNameErrorTV");
    private static final By TO_PAYMENT = id("paymentBtn");

    public CheckoutAddressPage waitUntilLoaded() {
        visible(FULL_NAME);
        return this;
    }

    @Step("Enter shipping address for {address.fullName}")
    public CheckoutAddressPage enterAddress(Address address) {
        waitUntilLoaded();
        fill("fullNameET", address.fullName());
        fill("address1ET", address.line1());
        fill("address2ET", address.line2());
        fill("cityET", address.city());
        fill("stateET", address.state());
        fill("zipET", address.zip());
        fill("countryET", address.country());
        hideKeyboard();
        return this;
    }

    private void fill(String resourceId, String value) {
        scrollToId(resourceId);
        type(id(resourceId), value);
    }

    @Step("Continue to payment")
    public CheckoutPaymentPage continueToPayment() {
        scrollToId("paymentBtn");
        tap(TO_PAYMENT);
        return new CheckoutPaymentPage().waitUntilLoaded();
    }

    @Step("Try to continue with an empty form")
    public CheckoutAddressPage continueExpectingErrors() {
        waitUntilLoaded();
        scrollToId("paymentBtn");
        tap(TO_PAYMENT);
        return this;
    }

    public boolean showsFullNameError() {
        scrollToId("fullNameErrorTV");
        return isShown(FULL_NAME_ERROR);
    }
}
