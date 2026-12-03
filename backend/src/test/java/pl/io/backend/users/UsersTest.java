package pl.io.backend.users;

import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.client.RestTestClient;
import org.springframework.web.client.RestClient;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;

public class UsersTest {
    private final RestTestClient client = RestTestClient.bindToServer()
            .baseUrl("http://localhost:8080").build();
    private final RestClient rest = RestClient.builder()
            .baseUrl("http://localhost:8080").build();

    private Map<String, Object> userCreatePayload(String username, String type, String firstName, String lastName, String email, String password) {
        Map<String, Object> payload = new HashMap<>();
        payload.put("username", username);
        payload.put("type", type);
        payload.put("first_name", firstName);
        payload.put("last_name", lastName);
        payload.put("email", email);
        payload.put("password", password);
        return payload;
    }

    @Test
    public void createUserTest() {

        Random r= new Random();

        client.post().uri("/users/")
                .contentType(MediaType.APPLICATION_JSON)
                .body(userCreatePayload("username - " + r.nextInt(1000000000), "admin", "first", "last", "email@example.com", "password"))
                .exchange()
                .expectStatus().isCreated()
                .expectBody()
                .jsonPath("$.id").isNotEmpty()
                .jsonPath("$.username").isEqualTo("username")
                .jsonPath("$.email").isEqualTo("email@example.com")
                .jsonPath("$.type").isEqualTo("admin");
    }
}
