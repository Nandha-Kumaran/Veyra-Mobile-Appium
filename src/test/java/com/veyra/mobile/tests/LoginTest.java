package com.veyra.mobile.tests;

import com.veyra.mobile.base.BaseTest;
import com.veyra.mobile.data.User;
import com.veyra.mobile.pages.CatalogPage;
import com.veyra.mobile.pages.LoginPage;
import com.veyra.mobile.pages.NavigationMenu;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import static org.assertj.core.api.Assertions.assertThat;

@Epic("Account")
@Feature("Login")
public class LoginTest extends BaseTest {

    @Test(groups = {"smoke", "regression"}, description = "Standard user can log in from the menu")
    public void standardUserCanLogIn() {
        CatalogPage catalog = launchApp()
                .header.openMenu()
                .goToLogin()
                .loginAs(User.STANDARD);

        NavigationMenu menu = catalog.header.openMenu();
        assertThat(menu.showsLogout()).as("menu offers Log Out once logged in").isTrue();
    }

    @Test(groups = "regression", description = "Locked-out user sees a clear error and stays on the login screen")
    public void lockedOutUserIsRejected() {
        LoginPage login = launchApp().header.openMenu().goToLogin().submit(User.LOCKED_OUT);

        assertThat(login.passwordError()).isEqualTo("Sorry this user has been locked out.");
        assertThat(login.isDisplayed()).isTrue();
    }

    @DataProvider(name = "missingFields")
    public Object[][] missingFields() {
        return new Object[][]{
                {"", "10203040", "username", "Username is required"},
                {"bod@example.com", "", "password", "Enter Password"},
        };
    }

    @Test(groups = "regression", dataProvider = "missingFields",
            description = "Login form validates required fields")
    public void requiredFieldsAreValidated(String username, String password, String field, String expected) {
        LoginPage login = launchApp().header.openMenu().goToLogin().submit(username, password);

        String actual = field.equals("username") ? login.usernameError() : login.passwordError();
        assertThat(actual).isEqualTo(expected);
    }
}
