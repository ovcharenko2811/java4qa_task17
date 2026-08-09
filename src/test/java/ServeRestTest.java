import io.restassured.RestAssured;
import org.junit.jupiter.api.*;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;


public class ServeRestTest {
    @BeforeAll
    static void setup() {
        RestAssured.baseURI = "https://serverest.dev";
        RestAssured.enableLoggingOfRequestAndResponseIfValidationFails();
    }

    @Test
    void shouldGetAllUsers(){
        given()
                .when()
                    .get("/usuarios")
                .then()
                    .statusCode(200)
                    .contentType("application/json")
                    .body("quantidade", greaterThan(0))
                    .body("usuarios",not(empty()));
    }

    @Test
    void shouldFindUserByEmail(){
        String email = given()
                .when()
                .get("/usuarios")
                .then()
                .statusCode(200)
                .contentType("application/json")
                .extract()
                .path("usuarios[0].email");

        given()
                .queryParam("email",email)
                .when()
                .get("/usuarios")
                .then()
                .statusCode(200)
                .contentType("application/json")
                .body("quantidade", equalTo(1))
                .body("usuarios[0].email", equalTo(email));

    }
}
