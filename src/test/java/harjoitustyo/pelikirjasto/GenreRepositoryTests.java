package harjoitustyo.pelikirjasto;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import jakarta.transaction.Transactional;

import harjoitustyo.pelikirjasto.domain.Genre;
import harjoitustyo.pelikirjasto.domain.GenreRepository;
import harjoitustyo.pelikirjasto.domain.GameRepository;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@Transactional
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
class GenreRepositoryTests {

    @Autowired
    private GenreRepository genreRepository;

    @Autowired
    private GameRepository gameRepository;

    // Etsitään genre nimen perusteella ja verrataan ID:hen
    @Test
    public void findByNameShouldReturnGenre() {
        Genre genre = genreRepository.findByGenreName("Survival");
        assertThat(genre).isNotNull();
        assertThat(genre.getId()).isEqualTo(3);
    }

    // Luodaan uusi genre
    @Test
    public void createNewGenre() {
        Genre genre = new Genre("Battle Royale");
        genreRepository.save(genre);
        assertThat(genre.getId()).isNotNull();
    }
    
    // Poistetaan genre
    @Test
    public void deleteGenre() {
        gameRepository.deleteAll();
        Genre genre = genreRepository.findByGenreName("Multiplayer");
        genreRepository.delete(genre);
        Genre deletedGenre = genreRepository.findByGenreName("Multiplayer");
        assertThat(deletedGenre).isNull();
    }

}