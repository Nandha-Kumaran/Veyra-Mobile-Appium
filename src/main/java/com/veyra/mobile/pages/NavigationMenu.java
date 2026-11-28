package com.veyra.mobile.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class NavigationMenu extends BasePage {

    private static final By LOGIN = accessibilityId("Login Menu Item");
    private static final By LOGOUT = accessibilityId("Logout Menu Item");

    @Step("Choose Log In from the menu")
    public LoginPage goToLogin() {
        tap(LOGIN);
        return new LoginPage();
    }

    public boolean showsLogout() {
        return isShown(LOGOUT);
    }

    public boolean showsLogin() {
        return isShown(LOGIN);
    }
}
