package com.veyra.mobile.data;

/**
 * Products shipped in the demo app's local catalog.
 * Note: the app deliberately crashes when opening the 2nd product or any product after the 6th
 * (see README, "Defects found"), so tests open {@link #BACKPACK}, the first card.
 */
public enum Product {
    BACKPACK("Sauce Labs Backpack"),
    BIKE_LIGHT("Sauce Labs Bike Light"),
    BOLT_TSHIRT("Sauce Labs Bolt T-Shirt"),
    FLEECE_JACKET("Sauce Labs Fleece Jacket"),
    ONESIE("Sauce Labs Onesie");

    private final String title;

    Product(String title) {
        this.title = title;
    }

    public String title() {
        return title;
    }
}
