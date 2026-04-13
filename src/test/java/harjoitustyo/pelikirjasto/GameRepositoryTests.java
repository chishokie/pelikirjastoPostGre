package harjoitustyo.pelikirjasto;

import java.time.LocalDate;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;

import harjoitustyo.pelikirjasto.domain.Game;
import harjoitustyo.pelikirjasto.domain.GameRepository;
import harjoitustyo.pelikirjasto.domain.Genre;
import harjoitustyo.pelikirjasto.domain.GenreRepository;
import jakarta.transaction.Transactional;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@Transactional
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
class GameRepositoryTests {

    @Autowired
    private GameRepository gameRepository;

    @Autowired
    private GenreRepository genreRepository;

    // Etsitään peliä nimen perusteella ja verrataan julkaisjaan
	@Test
	public void findByNimiShouldReturnGame() {
		List<Game> games = gameRepository.findByNimi("PEAK");
        assertThat(games).hasSize(1);
        assertThat(games.get(0).getJulkaisija()).isEqualTo("Aggro Crab, Landfall");
	}

    // Luodaan uusi peli ja genre
	@Test
	public void createNewGame () {
        Genre genre = new Genre("Testi genre");
        genreRepository.save(genre);
        Game game = new Game("Testi peli", "Testi kehittäjä", "Testi julkaisija", LocalDate.of(2000, 11, 11));
        gameRepository.save(game);
        assertThat(game.getId()).isNotNull();
	}

    // Poistetaan peli
    @Test
    public void deleteGame() {
        Genre genre = new Genre("Testi genre");
        genreRepository.save(genre);
        Game game = new Game("Testi peli", "Testi kehittäjä", "Testi julkaisija", LocalDate.of(2000, 11, 11));
        gameRepository.save(game);

        gameRepository.delete(game);
        Game deletedGame = gameRepository.findByJulkaisija("Testi julkaisija");
        assertThat(deletedGame).isNull();
    }

}
