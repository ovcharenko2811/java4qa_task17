package task19;

import task19.pages.LoginPage;
import org.junit.jupiter.api.Test;

public class PageObjectTest {

        @Test
        void case1() {
            LoginPage loginPage = new LoginPage();

            loginPage
                    .open()
                    .verifyLoginPageHeader("Login Page")
                    .enterUsername("tomsmith")
                    .enterPassword("SuperSecretPassword!")
                    .clickLogin()
                    .verifySuccessMessage()
                    .verifyLogoutButtonVisible()
                    .clickLogout()
                    .verifyLoginPageHeader("Login Page");
        }

        @Test
        void case2() {
            LoginPage loginPage = new LoginPage();

            loginPage
                    .open()
                    .verifyElementalSeleniumLinkPresent("Elemental Selenium")
                    .enterUsername("admin")
                    .enterPassword("1234")
                    .clickLogin()
                    .verifyErrorMessage("Your username is invalid!");
        }
    }
