package api;

import io.restassured.response.Response;
import models.Usuario;

import static io.restassured.RestAssured.given;

/**
 * Вспомогательный класс для работы с API пользователей ServeRest.
 * Инкапсулирует HTTP-операции, чтобы тесты не дублировали код запросов.
 */
public class UserApi {

    private UserApi() {
    }

    /**
     * Создаёт нового пользователя и возвращает его _id.
     */
    public static String createUser(Usuario usuario) {
        return given()
                .contentType("application/json")
                .body(usuario)
                .when()
                .post("/usuarios")
                .then()
                .statusCode(201)
                .extract()
                .path("_id");
    }

    /**
     * Создаёт пользователя с уникальным email и возвращает его.
     */
    public static Usuario createRandomUser() {
        Usuario usuario = new Usuario(
                "Тайный Покупатель",
                "spy_" + System.currentTimeMillis() + "@qa.com",
                "secret123",
                "true"
        );
        createUser(usuario);
        return usuario;
    }

    /**
     * Обновляет данные пользователя.
     */
    public static void updateUser(String id, Usuario usuario) {
        given()
                .contentType("application/json")
                .pathParam("id", id)
                .body(usuario)
                .when()
                .put("/usuarios/{id}")
                .then()
                .statusCode(200);
    }

    /**
     * Выполняет вход и возвращает токен авторизации.
     */
    public static String login(Usuario usuario) {
        return given()
                .contentType("application/json")
                .body(usuario)
                .when()
                .post("/login")
                .then()
                .statusCode(200)
                .extract()
                .path("authorization");
    }

    /**
     * Удаляет пользователя по id с использованием токена.
     */
    public static void deleteUser(String id, String token) {
        given()
                .pathParam("id", id)
                .header("Authorization", token)
                .when()
                .delete("/usuarios/{id}")
                .then()
                .statusCode(200);
    }

    /**
     * Получает пользователя по id. Возвращает Response для проверки.
     */
    public static Response getUserById(String id) {
        return given()
                .pathParam("id", id)
                .when()
                .get("/usuarios/{id}");
    }
}