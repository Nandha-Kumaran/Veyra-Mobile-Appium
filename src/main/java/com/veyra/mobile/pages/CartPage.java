package com.veyra.mobile.pages;

import com.veyra.mobile.utils.Prices;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.math.BigDecimal;
import java.util.List;

public class CartPage extends BasePage {

    private static final By ITEM_TITLES = id("titleTV");
    private static final By ITEM_QUANTITIES = id("noTV");
    private static final By REMOVE = id("removeBt");
    private static final By TOTAL_PRICE = id("totalPriceTV");
    private static final By ITEMS_COUNT = id("itemsTV");
    private static final By CHECKOUT = id("cartBt");
    private static final By EMPTY_STATE = id("noItemTitleTV");

    public final HeaderBar header = new HeaderBar();

    public List<String> itemTitles() {
        return allVisible(ITEM_TITLES).stream().map(WebElement::getText).toList();
    }

    public int firstItemQuantity() {
        return Integer.parseInt(textOf(ITEM_QUANTITIES).trim());
    }

    public BigDecimal total() {
        scrollToId("totalPriceTV");
        return Prices.parse(textOf(TOTAL_PRICE));
    }

    /** Item count from the summary label, for example "3 items". */
    public int itemCount() {
        scrollToId("itemsTV");
        return Integer.parseInt(textOf(ITEMS_COUNT).replaceAll("[^0-9]", ""));
    }

    @Step("Remove the first item from the cart")
    public CartPage removeFirstItem() {
        tap(REMOVE);
        return this;
    }

    public boolean isEmpty() {
        return isShown(EMPTY_STATE);
    }

    @Step("Proceed to checkout while logged out")
    public LoginPage checkoutAsGuest() {
        scrollToId("cartBt");
        tap(CHECKOUT);
        return new LoginPage();
    }

    @Step("Proceed to checkout")
    public CheckoutAddressPage checkout() {
        scrollToId("cartBt");
        tap(CHECKOUT);
        return new CheckoutAddressPage();
    }
}
