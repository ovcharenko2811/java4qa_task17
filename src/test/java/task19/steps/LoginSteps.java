package task19.steps;

import task19.pages.LoginPage;
import io.cucumber.java.ru.Дано;
import io.cucumber.java.ru.Когда;
import io.cucumber.java.ru.Тогда;
import io.cucumber.java.ru.И;

public class LoginSteps {

    private LoginPage loginPage;

    public LoginSteps() {
        this.loginPage = new LoginPage();
    }

    @Дано("я открыл страницу логина")
    public void openLoginPage() {
        loginPage.open();
    }

    @Тогда("заголовок страницы должен содержать {string}")
    public void verifyPageHeader(String expectedHeader) {
        loginPage.verifyLoginPageHeader(expectedHeader);
    }

    @Когда("я ввожу логин {string} и пароль {string}")
    public void enterCredentials(String username, String password) {
        loginPage
                .enterUsername(username)
                .enterPassword(password);
    }

    @И("я нажимаю кнопку Login")
    public void clickLogin() {
        loginPage.clickLogin();
    }

    @Тогда("я должен увидеть сообщение {string}")
    public void verifyMessage(String expectedMessage) {
        if (expectedMessage.contains("secure area")) {
            loginPage.verifySuccessMessage();
        } else {
            loginPage.verifyErrorMessage(expectedMessage);
        }
    }

    @И("кнопка Logout должна быть видима")
    public void verifyLogoutVisible() {
        loginPage.verifyLogoutButtonVisible();
    }

    @Когда("я нажимаю кнопку Logout")
    public void clickLogout() {
        loginPage.clickLogout();
    }

    @Тогда("ссылка {string} должна присутствовать")
    public void verifyElementalSeleniumLink(String linkText) {
        loginPage.verifyElementalSeleniumLinkPresent(linkText);
    }
}