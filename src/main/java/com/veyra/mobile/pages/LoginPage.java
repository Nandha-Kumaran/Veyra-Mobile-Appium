package com.veyra.mobile.pages;

import com.veyra.mobile.data.User;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class LoginPage extends BasePage {

    private static final By USERNAME = id("nameET");
    private static final By PASSWORD = id("passwordET");
    private static final By LOGIN = id("loginBtn");
    private static final By USERNAME_ERROR = id("nameErrorTV");
    private static final By PASSWORD_ERROR = id("passwordErrorTV");

    public LoginPage waitUntilLoaded() {
        visible(USERNAME);
        return this;
    }

    @Step("Submit login as {username}")
    public LoginPage submit(String username, String password) {
        waitUntilLoaded();
        type(USERNAME, username);
        type(PASSWORD, password);
        hideKeyboard();
        scrollToId("loginBtn");
        tap(LOGIN);
        return this;
    }

    public LoginPage submit(User user) {
        return submit(user.username(), user.password());
    }

    /** Logs in from the menu; the app returns to the catalog. */
    public CatalogPage loginAs(User user) {
        submit(user);
        return new CatalogPage().waitUntilLoaded();
    }

    /** Logs in from the cart; the app continues to the shipping address step. */
    public CheckoutAddressPage loginToCheckout(User user) {
        submit(user);
        return new CheckoutAddressPage();
    }

    public String usernameError() {
        return textOf(USERNAME_ERROR);
    }

    public String passwordError() {
        return textOf(PASSWORD_ERROR);
    }

    public boolean isDisplayed() {
        return isShown(LOGIN);
    }
}
