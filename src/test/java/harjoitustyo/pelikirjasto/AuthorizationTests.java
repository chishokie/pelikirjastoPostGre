package harjoitustyo.pelikirjasto;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import jakarta.transaction.Transactional;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.httpBasic;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;

@SpringBootTest
@Transactional
@AutoConfigureMockMvc
public class AuthorizationTests {

    @Autowired
    private MockMvc mockMvc;

    // Käyttäjän poistaminen MODERATOR roolilla
    @Test
    @WithMockUser(username = "moderator", roles = {"MODERATOR"})
    public void shouldDenyModeratorDeleteUser() throws Exception {
        mockMvc.perform(get("/deleteUser/1")
                .with(httpBasic("moderator", "moderator")))
            .andExpect(status().isForbidden());
    }

    // Pelin poistaminen USER roolilla
    @Test
    @WithMockUser(username = "user", roles = {"USER"})
    public void shouldDenyUserDeleteGame() throws Exception {
        mockMvc.perform(get("/deleteGame/1")
                .with(httpBasic("user", "user")))
            .andExpect(status().isForbidden());
    }

    // Pelin poistaminen MODERATOR roolilla
    @Test
    @WithMockUser(username = "moderator", roles = {"MODERATOR"})
    public void shouldAllowModeratorDeleteGame() throws Exception {
        mockMvc.perform(get("/deleteGame/1")
                .with(httpBasic("moderator", "moderator")))
            .andExpect(status().isFound())
            .andExpect(redirectedUrl("/games"));;
    }

    // Pelin lisääminen USER roolilla
    @Test
    @WithMockUser(username = "user", roles = {"USER"})
    public void shouldAllowUserAddGame() throws Exception {
        mockMvc.perform(get("/addGame")
                .with(httpBasic("user", "user")))
            .andExpect(status().isOk());
    }

    // Pelin poistaminen ADMIN roolilla
    @Test
    @WithMockUser(username = "admin", roles = {"ADMIN"})
    public void shouldAllowAdminDeleteGame() throws Exception {
        mockMvc.perform(get("/deleteGame/2")
                .with(httpBasic("admin", "admin")))
            .andExpect(status().isFound())
            .andExpect(redirectedUrl("/games"));;
    }

    // Pelin lisääminen ADMIN roolilla
    @Test
    @WithMockUser(username = "admin", roles = {"ADMIN"})
    public void shouldAllowAdminEditUser() throws Exception {
        mockMvc.perform(get("/editUser/3")
                .with(httpBasic("admin", "admin")))
            .andExpect(status().isOk());
    }

}