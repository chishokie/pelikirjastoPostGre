package harjoitustyo.pelikirjasto.web;

import java.util.Optional;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;

import harjoitustyo.pelikirjasto.domain.Game;
import harjoitustyo.pelikirjasto.domain.GameRepository;



@RestController
public class RestGameController {
    private final GameRepository gameRepository;

    public RestGameController(GameRepository gameRepository) {
        this.gameRepository = gameRepository;
    }

    // Pelien listaus
    @GetMapping("/gamelist")
    public Iterable<Game> findAllGames() {
        return gameRepository.findAll();
    }

    // Tietyn pelin listaus
    @GetMapping("/gamelist/{id}")
    public Optional<Game> findById(@PathVariable("id") Long id) {
        return gameRepository.findById(id);
    }

    // Lisää peli
    @PreAuthorize("hasAnyRole('ADMIN', 'MODERATOR')")
    @PostMapping("/gamelist")
    public Game saveGame(@RequestBody Game game) {
        return gameRepository.save(game);
    }

    // Muokkaa peliä
    @PreAuthorize("hasAnyRole('ADMIN', 'MODERATOR')")
    @PutMapping("/gamelist/{id}")
    public Game saveEditedGame(@RequestBody Game editedGame, @PathVariable Long id) {
        editedGame.setId(id);
        return gameRepository.save(editedGame);
    }

    // Poista peli
    @PreAuthorize("hasAnyRole('ADMIN', 'MODERATOR')")
    @DeleteMapping("/gamelist/{id}")
    public Iterable<Game> deleteGame(@PathVariable Long id) {
        gameRepository.deleteById(id);
        return gameRepository.findAll();
    }
}
