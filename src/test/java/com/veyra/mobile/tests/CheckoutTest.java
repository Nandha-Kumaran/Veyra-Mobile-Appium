package com.veyra.mobile.tests;

import com.veyra.mobile.base.BaseTest;
import com.veyra.mobile.data.Address;
import com.veyra.mobile.data.PaymentCard;
import com.veyra.mobile.data.Product;
import com.veyra.mobile.data.User;
import com.veyra.mobile.pages.CheckoutAddressPage;
import com.veyra.mobile.pages.CheckoutCompletePage;
import com.veyra.mobile.pages.ReviewOrderPage;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.testng.annotations.Test;

import static org.assertj.core.api.Assertions.assertThat;

@Epic("Shopping")
@Feature("Checkout")
public class CheckoutTest extends BaseTest {

    @Test(groups = {"smoke", "regression"},
            description = "Guest adds a product, logs in at checkout and completes the order end to end")
    @Severity(SeverityLevel.CRITICAL)
    public void guestCompletesCheckout() {
        Address address = Address.sample();

        ReviewOrderPage review = launchApp()
                .openProduct(Product.BACKPACK)
                .addToCart()
                .header.openCart()
                .checkoutAsGuest()
                .loginToCheckout(User.STANDARD)
                .enterAddress(address)
                .continueToPayment()
                .enterCard(PaymentCard.sample())
                .reviewOrder();

        assertThat(review.shipToName()).isEqualTo(address.fullName());

        CheckoutCompletePage complete = review.placeOrder();
        assertThat(complete.headline()).isEqualTo("Checkout Complete");
        assertThat(complete.thankYouMessage()).isEqualTo("Thank you for your order");

        assertThat(complete.continueShopping().header.cartCount()).as("cart is emptied after the order").isZero();
    }

    @Test(groups = "regression", description = "Shipping address form blocks an empty submission")
    public void shippingAddressIsRequired() {
        CheckoutAddressPage address = launchApp()
                .openProduct(Product.BOLT_TSHIRT)
                .addToCart()
                .header.openCart()
                .checkoutAsGuest()
                .loginToCheckout(User.STANDARD)
                .continueExpectingErrors();

        assertThat(address.showsFullNameError()).isTrue();
    }
}
