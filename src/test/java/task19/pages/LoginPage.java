package task19.pages;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;

public class LoginPage {

    private final SelenideElement usernameField = $("#username");
    private final SelenideElement passwordField = $("#password");
    private final SelenideElement loginButton = $("button[type='submit']");
    private final SelenideElement flashMessage = $("#flash");
    private final SelenideElement logoutButton = $("a[href='/logout']");
    private final SelenideElement elementalSeleniumLink = $("a[href='http://elementalselenium.com/']");
    private final SelenideElement pageHeader = $("h2");

    public LoginPage open() {
        Selenide.open("https://the-internet.herokuapp.com/login");
        return this;
    }

    public LoginPage enterUsername(String username) {
        usernameField.setValue(username);
        return this;
    }

    public LoginPage enterPassword(String password) {
        passwordField.setValue(password);
        return this;
    }

    public LoginPage clickLogin() {
        loginButton.click();
        return this;
    }

    public LoginPage verifyLoginPageHeader(String expectedHeader) {
        pageHeader.shouldHave(text(expectedHeader));
        return this;
    }

    public LoginPage verifySuccessMessage() {
        flashMessage.shouldHave(text("You logged into a secure area!"));
        return this;
    }

    public LoginPage verifyErrorMessage(String expectedMessage) {
        flashMessage.shouldHave(text(expectedMessage));
        return this;
    }

    public LoginPage verifyLogoutButtonVisible() {
        logoutButton.should(visible);
        return this;
    }

    public LoginPage clickLogout() {
        logoutButton.click();
        return this;
    }

    public LoginPage verifyElementalSeleniumLinkPresent(String linkText) {
        elementalSeleniumLink.shouldHave(text(linkText));
        return this;
    }
}
