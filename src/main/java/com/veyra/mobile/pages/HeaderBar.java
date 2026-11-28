package com.veyra.mobile.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;

import java.time.Duration;

/** The app bar shown above most screens: menu, sort and cart. */
public class HeaderBar extends BasePage {

    private static final By MENU = accessibilityId("View menu");
    private static final By SORT = id("sortIV");
    private static final By CART = id("cartRL");
    private static final By CART_COUNT = id("cartTV");

    @Step("Open the side menu")
    public NavigationMenu openMenu() {
        tap(MENU);
        return new NavigationMenu();
    }

    @Step("Open the sort options")
    public SortDialog openSort() {
        tap(SORT);
        return new SortDialog();
    }

    @Step("Open the cart")
    public CartPage openCart() {
        tap(CART);
        return new CartPage();
    }

    /** Number shown on the cart badge, or 0 when the badge is hidden. */
    public int cartCount() {
        if (!isShown(CART_COUNT, Duration.ofSeconds(2))) {
            return 0;
        }
        String text = driver.findElement(CART_COUNT).getText().trim();
        return text.isEmpty() ? 0 : Integer.parseInt(text);
    }
}
