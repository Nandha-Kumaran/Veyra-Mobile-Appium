package com.veyra.mobile.tests;

import com.veyra.mobile.base.BaseTest;
import com.veyra.mobile.data.Product;
import com.veyra.mobile.pages.CartPage;
import com.veyra.mobile.pages.ProductDetailPage;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import org.testng.annotations.Test;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;

@Epic("Shopping")
@Feature("Cart")
public class CartTest extends BaseTest {

    @Test(groups = {"smoke", "regression"}, description = "Adding a product updates the cart badge and cart contents")
    public void addSingleProductToCart() {
        ProductDetailPage detail = launchApp().openProduct(Product.BACKPACK).addToCart();
        assertThat(detail.header.cartCount()).isEqualTo(1);

        CartPage cart = detail.header.openCart();
        assertThat(cart.itemTitles()).containsExactly(Product.BACKPACK.title());
        assertThat(cart.total()).isEqualByComparingTo("29.99");
    }

    @Test(groups = "regression", description = "Quantity chosen on the product page carries into the cart total")
    public void quantityIsReflectedInTotal() {
        ProductDetailPage detail = launchApp().openProduct(Product.BIKE_LIGHT);
        BigDecimal unitPrice = detail.price();

        detail.increaseQuantity(2);
        assertThat(detail.quantity()).isEqualTo(3);

        CartPage cart = detail.addToCart().header.openCart();
        assertThat(cart.itemCount()).isEqualTo(3);
        assertThat(cart.total()).isEqualByComparingTo(unitPrice.multiply(BigDecimal.valueOf(3)));
    }

    @Test(groups = "regression", description = "Quantity cannot go below zero, and Add to cart is disabled at zero")
    public void zeroQuantityDisablesAddToCart() {
        ProductDetailPage detail = launchApp().openProduct(Product.ONESIE).decreaseQuantity(1);

        assertThat(detail.quantity()).isZero();
        assertThat(detail.isAddToCartEnabled()).isFalse();
    }

    @Test(groups = "regression", description = "Removing the only item empties the cart")
    public void removeItemEmptiesCart() {
        CartPage cart = launchApp().openProduct(Product.FLEECE_JACKET).addToCart()
                .header.openCart()
                .removeFirstItem();

        assertThat(cart.isEmpty()).isTrue();
        assertThat(cart.header.cartCount()).isZero();
    }
}
