package api;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class GetUsersTest {

    @Test
public void obtenerListaUsuariosPagina2() {

    RestAssured.baseURI = "https://dummyjson.com";

    Response response =
            RestAssured
                    .given()
                        .accept(ContentType.JSON)
                    .when()
                        .get("/users?limit=10&skip=10")
                    .then()
                        .log().ifValidationFails()
                        .statusCode(200)
                        .extract()
                        .response();

    int total = response.jsonPath().getInt("total");
    assertTrue(total > 0, "El total de usuarios debe ser mayor a 0");

    System.out.println("Respuesta OK - Usuarios obtenidos");
    }
}
