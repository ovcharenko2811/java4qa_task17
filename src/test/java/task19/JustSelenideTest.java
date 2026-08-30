package task19;

import com.codeborne.selenide.Selenide;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class JustSelenideTest {
    private String baseUrl = "https://the-internet.herokuapp.com/";

    @Test
    void case1(){
        Selenide.open(baseUrl);
        $("a[href='/login']").click();
        $("h2").shouldHave(text("Login Page"));
        $("#username").setValue("tomsmith");
        $("#password").setValue("SuperSecretPassword!");
        $("button[type='submit']").click();
        $("#flash").shouldHave(text("You logged into a secure area!"));
        $("a[href='/logout']").should(visible);
        $("a[href='/logout']").click();
        $("h2").shouldHave(text("Login Page"));
    }

    @Test
    void case2(){
        Selenide.open(baseUrl);
        $("a[href='/login']").click();
        $("a[href='http://elementalselenium.com/']").shouldHave(text("Elemental Selenium"));
        $("#username").setValue("admin");
        $("#password").setValue("1234");
        $("button[type='submit']").click();
        $("#flash").shouldHave(text("Your username is invalid!"));
    }
}
