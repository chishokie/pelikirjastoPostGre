package harjoitustyo.pelikirjasto;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;
import jakarta.transaction.Transactional;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.httpBasic;

@SpringBootTest
@Transactional
@AutoConfigureMockMvc
public class AuthenticationTests {

    @Autowired
    private MockMvc mockMvc;

    // Pääsy /games tuntemattomalla käyttäjällä
    @Test
    public void shouldFailForUnknownUser() throws Exception {
        mockMvc.perform(get("/games")
            .with(httpBasic("unknown", "unknown")))
            .andExpect(status().isUnauthorized());
    }

    // Pääsy /users väärällä ADMIN salasanalla
    @Test
    public void shouldFailForAdminWrongPasswordUsers() throws Exception {
        mockMvc.perform(get("/users")
            .with(httpBasic("admin", "wrong")))
            .andExpect(status().isUnauthorized());
    }

    // Pääsy /addGame väärällä ADMIN salasanalla
    @Test
    public void shouldFailForModeratorWrongPasswordAddGame() throws Exception {
        mockMvc.perform(get("/addGame")
            .with(httpBasic("moderator", "wrong")))
            .andExpect(status().isUnauthorized());
    }

    // Pääsy /games väärillä tunnuksilla
    @Test
    public void shouldFailForUserWrongPasswordGames() throws Exception {
        mockMvc.perform(get("/games")
            .with(httpBasic("user", "wrong")))
            .andExpect(status().isUnauthorized());
    }

    // Pääsy /users ADMIN käyttäjällä
    @Test
    public void shouldAllowAdminUsers() throws Exception {
        mockMvc.perform(get("/users")
            .with(httpBasic("admin", "admin")))
            .andExpect(status().isOk());
    }

    // Pääsy /addGame MODERATOR käyttäjällä
    @Test
    public void shouldAllowModeratorAddGame() throws Exception {
        mockMvc.perform(get("/addGame")
            .with(httpBasic("moderator", "moderator")))
            .andExpect(status().isOk());
    }

    // Pääsy /games USER käyttäjällä
    @Test
    public void shouldAllowUserGames() throws Exception {
        mockMvc.perform(get("/games")
            .with(httpBasic("user", "user")))
            .andExpect(status().isOk());
    }

}