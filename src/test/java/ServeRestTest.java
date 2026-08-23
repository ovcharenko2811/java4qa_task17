import io.restassured.RestAssured;
import models.Usuario;
import org.junit.jupiter.api.*;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
@DisplayName("🛒 ServeRest — Тайный покупатель")
public class ServeRestTest {

    // Поле для хранения _id между тестами
    private static String userId;

    // Поле для хранения email между тестами
    private static String userEmail;

    // Поле для хранения токена авторизации
    private static String authToken;

    @BeforeAll
    static void setup() {
        RestAssured.baseURI = "https://serverest.dev";
        RestAssured.enableLoggingOfRequestAndResponseIfValidationFails();
    }

    @Test
    @Order(1)
    @DisplayName("👥 Задание 2. Кто здесь уже покупал? — простой GET")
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
    @Order(2)
    @DisplayName("🔍 Задание 3. Досье на клиента — GET с query-параметром")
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

    @Test
    @Order(3)
    @DisplayName("📝 Задание 4. Открываем новый аккаунт — POST")
    void shouldCreateNewUser(){
        // Генерируем уникальный email
        String uniqueEmail = "spy_" + System.currentTimeMillis() + "@qa.com";
        userEmail = uniqueEmail;

        String requestBody = """
                {
                    "nome": "Тайный Покупатель",
                    "email": "%s",
                    "password": "secret123",
                    "administrador": "true"
                }
                """.formatted(uniqueEmail);

        var response = given()
                .contentType("application/json")
                .body(requestBody)
                .when()
                .post("/usuarios")
                .then()
                .statusCode(201)
                .body("message",equalTo("Cadastro realizado com sucesso"))
                .body("_id", not(empty()))
                .extract();

        // Сохраняем _id для последующих тестов
        userId = response.path("_id");

        System.out.println("✅ Создан пользователь с ID: " + userId);
    }

    @Test
    @Order(4)
    @DisplayName("✏️ Задание 5. Смена данных клиента — PUT")
    void shouldUpdateUser(){
        String updateBody = """
                {
                    "nome": "Обновлённый Покупатель",
                    "email": "%s",
                    "password": "secret123",
                    "administrador": "false"
                }
                """.formatted(userEmail);

        given()
                .contentType("application/json")
                .pathParam("id", userId)
                .body(updateBody)
                .when()
                    .put("/usuarios/{id}")
                .then()
                    .statusCode(200)
                    .body("message", equalTo("Registro alterado com sucesso"));
    }

    @Test
    @Order(5)
    @DisplayName("🔐 Задание 6.1. Ключ от служебного входа — авторизация")
    void shouldLogin() {
        String loginBody = """
                {
                    "email": "%s",
                    "password": "secret123"
                }
                """.formatted(userEmail);

        authToken = given()
                .contentType("application/json")
                .body(loginBody)
                .when()
                .post("/login")
                .then()
                .statusCode(200)
                .body("message", equalTo("Login realizado com sucesso"))
                .body("authorization", not(empty()))
                .extract()
                .path("authorization");

        System.out.println("✅ Токен получен: " + authToken);
    }

    @Test
    @Order(6)
    @DisplayName("🔐 Задание 6.2. Удаляем пользователя — DELETE")
    void shouldDeleteUser(){
        given()
                .pathParam("id", userId)
                .header("Authorization", authToken)
                .when()
                .delete("/usuarios/{id}")
                .then()
                .statusCode(200)
                .body("message", equalTo("Registro excluído com sucesso"));

        given()
                .pathParam("id", userId)
                .when()
                .get("/usuarios/{id}")
                .then()
                .statusCode(400)
                .body("message", equalTo("Usuário não encontrado"));
    }

    @Test
    @Order(7)
    @DisplayName("🎁 Задание 7: Каталог товаров")
    void shouldGetAllProducts(){
        var response = given()
                .when()
                .get("/produtos")
                .then()
                .statusCode(200)
                .body("quantidade", greaterThan(0))
                .body("produtos.preco", everyItem(greaterThan(0)))
                .body("produtos.nome", everyItem(not(empty())))
                .extract();

        // Проверяем, что первый товар из ответа присутствует в списке
        String firstProductName = response.path("produtos.nome[0]");
        given()
                .when()
                .get("/produtos")
                .then()
                .statusCode(200)
                .body("produtos.nome", hasItem(firstProductName));

        System.out.println("✅ Найдено товаров: " + response.path("quantidade"));
        System.out.println("✅ Первый товар: " + firstProductName);
    }

    @Test
    @Order(8)
    @DisplayName("★ Создание пользователя через DTO (сериализация)")
    void shouldCreateUserFromDto() {
        Usuario usuario = new Usuario(
                "DTO Покупатель",
                "dto_" + System.currentTimeMillis() + "@qa.com",
                "secret123",
                "true"
        );
        String dtoUserId = given()
                .contentType("application/json")
                .body(usuario)
                .when()
                .post("/usuarios")
                .then()
                .statusCode(201)
                .body("message", equalTo("Cadastro realizado com sucesso"))
                .body("_id", not(empty()))
                .extract()
                .path("_id");

        // Очистка: логинимся под созданным пользователем и удаляем его
        String dtoToken = given()
                .contentType("application/json")
                .body("""
                        {
                            "email": "%s",
                            "password": "secret123"
                        }
                        """.formatted(usuario.getEmail()))
                .when()
                .post("/login")
                .then()
                .statusCode(200)
                .extract()
                .path("authorization");

        given()
                .pathParam("id", dtoUserId)
                .header("Authorization", dtoToken)
                .when()
                .delete("/usuarios/{id}")
                .then()
                .statusCode(200)
                .body("message", equalTo("Registro excluído com sucesso"));
    }
}
