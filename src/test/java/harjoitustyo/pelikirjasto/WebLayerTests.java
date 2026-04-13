package harjoitustyo.pelikirjasto;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;
import jakarta.transaction.Transactional;

import harjoitustyo.pelikirjasto.domain.Game;
import harjoitustyo.pelikirjasto.domain.GameRepository;

import org.springframework.security.test.context.support.WithMockUser;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.time.LocalDate;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.hamcrest.Matchers.containsString;

@SpringBootTest
@Transactional
@AutoConfigureMockMvc(addFilters = false)
@WithMockUser(username = "testuser", roles = {"ADMIN"})
public class WebLayerTests {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private GameRepository gameRepository;

    // index.html
    @Test
    public void testDefaultMessage() throws Exception {
        this.mockMvc.perform(get("/index"))
            .andDo(print())
            .andExpect(status().isOk())
            .andExpect(content().string(containsString("Kirjaudu sisään pelikirjastoon")));
    }

    // games.html
    @Test
    public void testGamesPage() throws Exception {
        mockMvc.perform(get("/games"))
            .andDo(print())
            .andExpect(status().isOk())
            .andExpect(content().string(containsString("Pelit")));
    }

    // home.html
    @Test
    public void testHomePage() throws Exception {
        mockMvc.perform(get("/home"))
            .andDo(print())
            .andExpect(status().isOk())
            .andExpect(content().string(containsString("Tervetuloa pelikirjastoon")));
    }

    // addGame.html
    @Test
    public void testAddGamePage() throws Exception {
        mockMvc.perform(get("/addGame"))
            .andDo(print())
            .andExpect(status().isOk())
            .andExpect(content().string(containsString("Lisää peli")));
    }

    // editGame.html
    @Test
    public void testEditGamePage() throws Exception {
        Game game = new Game("Testi peli", "Testi kehittäjä", "Testi julkaisija", LocalDate.of(2000, 11, 11));
        game = gameRepository.save(game);

        mockMvc.perform(get("/editGame/" + game.getId()))
            .andDo(print())
            .andExpect(status().isOk())
            .andExpect(content().string(containsString("Muokkaa peliä")));
    }

    // gameInfo.html
    @Test
    public void testGameInfoPage() throws Exception {
        mockMvc.perform(get("/gameInfo"))
            .andDo(print())
            .andExpect(status().isOk())
            .andExpect(content().string(containsString("Opi peleistä")));
    }

    // users.html
    @Test
    public void testUsersPage() throws Exception {
        mockMvc.perform(get("/users"))
            .andDo(print())
            .andExpect(status().isOk())
            .andExpect(content().string(containsString("Käyttäjät")));
    }

    // signIn.html
    @Test
    public void testSignInPage() throws Exception {
        mockMvc.perform(get("/signin"))
            .andDo(print())
            .andExpect(status().isOk())
            .andExpect(content().string(containsString("Kirjaudu sisään")));
    }

    // signUp.html
    @Test
    public void testSignUpPage() throws Exception {
        mockMvc.perform(get("/signup"))
            .andDo(print())
            .andExpect(status().isOk())
            .andExpect(content().string(containsString("Luo tili")));
    }

}
