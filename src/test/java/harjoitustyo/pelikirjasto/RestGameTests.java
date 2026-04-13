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

@SpringBootTest
@Transactional
@AutoConfigureMockMvc(addFilters = false)
@WithMockUser(username = "testuser", roles = {"ADMIN"})
public class RestGameTests {

    @Autowired
	private MockMvc mockMvc;

    // GET games
    public void testGetGameWithoutAuth() throws Exception {
        mockMvc.perform(get("/gamelist"))
            .andExpect(status().isOk());
    }

    // POST game
    @Test
    public void testPostGame() throws Exception {
        String newGameJson =  """
        {
            "nimi": "Testi peli",
            "kehittaja": "Testi kehittäjä",
            "julkaisija": "Testi julkaisija",
            "julkaisupaiva": "2000-11-11",
            "genret": [
                {
                    "id": 3
                },
                {
                    "id": 6
                }
            ]
        }
        """;

        mockMvc.perform(post("/gamelist")
            .contentType(MediaType.APPLICATION_JSON)
            .content(newGameJson))
            .andExpect(status().isOk());  
    }

    // PUT game
    @Test
    public void testPutGame() throws Exception {
        String updatedGameJson = """
        {
            "nimi":"Updated peli",
            "kehittaja":"Updated kehittäjä",
            "julkaisija":"Updated julkaisija",
            "julkaisupaiva":"2000-12-12",
            "genret": [
                {
                    "id": 2
                },
                {
                    "id": 4
                }
            ]
        }
        """;

        mockMvc.perform(put("/gamelist/1")
            .contentType(MediaType.APPLICATION_JSON)
            .content(updatedGameJson))
            .andExpect(status().isOk());
    }
    
    // DELETE game
    @Test
    public void testDeleteGame() throws Exception {
        mockMvc.perform(delete("/gamelist/1"))
            .andExpect(status().isOk());
    }

}
