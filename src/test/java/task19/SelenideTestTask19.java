package task19;

import com.codeborne.selenide.Selenide;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.title;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class SelenideTestTask19 {
    private String baseUrl = "https://the-internet.herokuapp.com/";

    @Test
    void case1(){
        Selenide.open(baseUrl);
        $("a[href='/login']").click();
        assertTrue(title().contains("Login Page"), "Заголовок должен содержать 'Login Page'");
        $("#username").setValue("tomsmith");
        $("#password").setValue("SuperSecretPassword!");
        $("button[type='submit']").click();
        $("#flash").shouldHave(text("You logged into a secure area!"));
        $("button[href='/logout']").should(visible);
        $("button[href='/logout']").click();
        assertTrue(title().contains("Login Page"), "После logout должен быть Login Page");
    }

    @Test
    void case2(){
        Selenide.open(baseUrl);
        $("a[href='/login']").click();
        $(".example a[href='http://elementalselenium.com/']").shouldHave(text("Elemental Selenium"));
        $("#username").setValue("admin");
        $("#password").setValue("1234");
        $("button[type='submit']").click();
        $("#flash").shouldHave(text("Your username is invalid!"));
    }
}
