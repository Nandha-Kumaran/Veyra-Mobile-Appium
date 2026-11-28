package com.veyra.mobile.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class SortDialog extends BasePage {

    public enum Order {
        NAME_ASC("nameAscCL"),
        NAME_DESC("nameDesCL"),
        PRICE_ASC("priceAscCL"),
        PRICE_DESC("priceDesCL");

        private final String resourceId;

        Order(String resourceId) {
            this.resourceId = resourceId;
        }
    }

    @Step("Sort the catalog by {order}")
    public CatalogPage sortBy(Order order) {
        tap(id(order.resourceId));
        return new CatalogPage();
    }
}
