package harjoitustyo.pelikirjasto;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import jakarta.transaction.Transactional;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@Transactional
@SpringBootTest
@AutoConfigureMockMvc(addFilters = false)
@WithMockUser(username = "testuser", roles = {"ADMIN"})
public class RestUserTests {

    @Autowired
    private MockMvc mockMvc;

    // GET users
    @Test
    public void testGetUsers() throws Exception {
        mockMvc.perform(get("/userlist"))
            .andExpect(status().isOk());
    }

    // POST user
    @Test
    public void testPostUser() throws Exception {
        String newUserJson = """
        {
            "kayttajanimi":"testuser",
            "salasana":"password",
            "etunimi":"Test",
            "sukunimi":"User",
            "syntymaaika":"2000-11-11",
            "rooli": {
                "id": 3
            }
        }
        """;

        mockMvc.perform(post("/userlist")
            .contentType(MediaType.APPLICATION_JSON)
            .content(newUserJson))
            .andExpect(status().isOk());
    }

    // PUT user
    @Test
    public void testPutGame() throws Exception {
        String updatedGameJson = """
        {
            "kayttajanimi":"updatedtestuser",
            "salasana":"updatedpassword",
            "etunimi":"Updatedtest",
            "sukunimi":"Updateduser",
            "syntymaaika":"2000-12-12",
            "rooli": {
                "id": 2
            }
        }
        """;

        mockMvc.perform(put("/userlist/1")
            .contentType(MediaType.APPLICATION_JSON)
            .content(updatedGameJson))
            .andExpect(status().isOk());
    }

    // DELETE user
    @Test
    public void testDeleteUser() throws Exception {
        mockMvc.perform(delete("/userlist/1"))
            .andExpect(status().isOk());
    }
    
}