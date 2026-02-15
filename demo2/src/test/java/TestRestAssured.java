import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class TestRestAssured {
    @Test
    public void test1() {
        JsonPath response = RestAssured
                .given()
                .get("https://playground.learnqa.ru/api/hello")
                .jsonPath();

//        assertEquals(200, response.getStatusCode());
        String answer = response.getString("answer");
        System.out.println(answer);
    }

    public void getBody() {
        Response response = RestAssured
                .given()
                .get("https://playground.learnqa.ru/api/hello")
                .andReturn();

//        assertEquals(200, response.getStatusCode());
        String answer = String.valueOf(response.getBody());
        System.out.println(answer);
    }
}
