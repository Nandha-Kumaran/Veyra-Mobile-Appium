package com.veyra.mobile.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class CheckoutCompletePage extends BasePage {

    private static final By HEADLINE = id("completeTV");
    private static final By THANK_YOU = id("thankYouTV");
    private static final By CONTINUE_SHOPPING = id("shoopingBt"); // sic: id as spelled in the app

    public CheckoutCompletePage waitUntilLoaded() {
        visible(HEADLINE);
        return this;
    }

    public String headline() {
        return textOf(HEADLINE);
    }

    public String thankYouMessage() {
        return textOf(THANK_YOU);
    }

    @Step("Continue shopping")
    public CatalogPage continueShopping() {
        tap(CONTINUE_SHOPPING);
        return new CatalogPage().waitUntilLoaded();
    }
}
