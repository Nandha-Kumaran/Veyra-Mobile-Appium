package com.veyra.mobile.tests;

import com.veyra.mobile.base.BaseTest;
import com.veyra.mobile.data.Product;
import com.veyra.mobile.pages.CatalogPage;
import com.veyra.mobile.pages.ProductDetailPage;
import com.veyra.mobile.pages.SortDialog.Order;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import org.testng.annotations.Test;

import java.math.BigDecimal;
import java.util.Comparator;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@Epic("Shopping")
@Feature("Catalog")
public class CatalogTest extends BaseTest {

    @Test(groups = "regression", description = "Sorting by price, low to high, orders the visible products")
    public void sortByPriceAscending() {
        CatalogPage catalog = launchApp().header.openSort().sortBy(Order.PRICE_ASC).waitUntilLoaded();

        List<BigDecimal> prices = catalog.visiblePrices();
        assertThat(prices).hasSizeGreaterThan(1).isSortedAccordingTo(Comparator.naturalOrder());
    }

    @Test(groups = "regression", description = "Sorting by price, high to low, orders the visible products")
    public void sortByPriceDescending() {
        CatalogPage catalog = launchApp().header.openSort().sortBy(Order.PRICE_DESC).waitUntilLoaded();

        assertThat(catalog.visiblePrices()).isSortedAccordingTo(Comparator.reverseOrder());
    }

    @Test(groups = "regression", description = "Sorting by name, Z to A, orders the visible products")
    public void sortByNameDescending() {
        CatalogPage catalog = launchApp().header.openSort().sortBy(Order.NAME_DESC).waitUntilLoaded();

        assertThat(catalog.visibleTitles()).isSortedAccordingTo(Comparator.<String>reverseOrder());
    }

    @Test(groups = "regression", description = "Product detail shows the product chosen in the catalog")
    public void productDetailMatchesCatalog() {
        ProductDetailPage detail = launchApp().openProduct(Product.BACKPACK);

        assertThat(detail.title()).isEqualTo(Product.BACKPACK.title());
        assertThat(detail.price()).isEqualByComparingTo("29.99");
    }
}
