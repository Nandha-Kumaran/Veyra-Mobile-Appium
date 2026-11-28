package com.veyra.mobile.tests;

import com.veyra.mobile.base.BaseTest;
import com.veyra.mobile.pages.CatalogPage;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.testng.annotations.Test;

import static org.assertj.core.api.Assertions.assertThat;

@Epic("Smoke")
public class SmokeTest extends BaseTest {

    @Test(groups = {"smoke", "regression"})
    @Severity(SeverityLevel.BLOCKER)
    @Description("The app launches straight into a populated product catalog with an empty cart.")
    public void appLaunchesToCatalog() {
        CatalogPage catalog = launchApp();

        assertThat(catalog.visibleTitles()).isNotEmpty().allMatch(t -> t.startsWith("Sauce Labs"));
        assertThat(catalog.visiblePrices()).allMatch(p -> p.signum() > 0);
        assertThat(catalog.header.cartCount()).isZero();
    }
}
