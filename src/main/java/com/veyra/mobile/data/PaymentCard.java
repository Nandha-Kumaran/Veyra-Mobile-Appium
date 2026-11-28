package com.veyra.mobile.data;

/** Dummy card details. The demo app does not process payments. */
public record PaymentCard(String holder, String number, String expiry, String securityCode) {

    public static PaymentCard sample() {
        return new PaymentCard("Rebecca Winter", "3258125675687891", "03/29", "123");
    }
}
