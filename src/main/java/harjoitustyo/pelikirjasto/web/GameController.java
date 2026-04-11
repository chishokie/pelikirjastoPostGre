package harjoitustyo.pelikirjasto.web;

import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;

import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import harjoitustyo.pelikirjasto.domain.AppUser;
import harjoitustyo.pelikirjasto.domain.AppUserRepository;
import harjoitustyo.pelikirjasto.domain.Game;
import harjoitustyo.pelikirjasto.domain.GameRepository;
import harjoitustyo.pelikirjasto.domain.Genre;
import harjoitustyo.pelikirjasto.domain.GenreRepository;
import jakarta.validation.Valid;

@Controller
public class GameController {
    
    private final GameRepository gameRepository;
    private final GenreRepository genreRepository;
    private final AppUserRepository userRepository;


    public GameController(GameRepository gameRepository, GenreRepository genreRepository, AppUserRepository userRepository) {
        this.gameRepository = gameRepository;
        this.genreRepository = genreRepository;
        this.userRepository = userRepository;
    }

    // Etusivu
    @GetMapping({"/", "/home"})
    public String home(Model model) {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        
        // Hakee olemassa olevaa käyttäjää
        AppUser user = userRepository.findByKayttajanimi(username);
        
        // Nimen näyttö
        if (user != null) {
            model.addAttribute("etunimi", user.getEtunimi());
        }

        return "home";
    }

    // Lista peleistä
    @GetMapping("/games")
    public String gameList(Model model) { 
        model.addAttribute("games", gameRepository.findAll());

        return "games";
    }
    
    // Lomake uuden pelin lisäämiseen
    @GetMapping("/addGame")
    public String addGameForm(Model model) {
        model.addAttribute("game", new Game());
        model.addAttribute("genres", genreRepository.findAll());

        return "addGame";
    }

    // Tallennetaan uusi peli
    @PostMapping("/saveGame")
    public String saveGame(@Valid @ModelAttribute Game game, BindingResult result, Model model) {
        
        // Genre kentän validointi
        if (game.getGenretIds() == null || game.getGenretIds().isEmpty()) {
            model.addAttribute("rooliError", "Valitse vähintään yksi genre");
            model.addAttribute("game", game);
            model.addAttribute("genres", genreRepository.findAll());

            return "addGame";
        }
        
        // Muiden kenttien validointi
        if (result.hasErrors()) {
            model.addAttribute("game", game);
            model.addAttribute("genres", genreRepository.findAll());

            return "addGame";
        }

        // Muuttaa ID:t genre-olioiksi
        Set<Genre> selectedGenres = new HashSet<>();
        for (Long id : game.getGenretIds()) {
            genreRepository.findById(id).ifPresent(selectedGenres::add);
        }
        game.setGenret(selectedGenres);

        // Peli tallennetaan
        gameRepository.save(game);

        return "redirect:/games";
    }

    // Poistetaan peli, vain ADMINille ja MODERATORille
    @PreAuthorize("hasAnyRole('ADMIN', 'MODERATOR')")
    @GetMapping("/deleteGame/{id}")
    public String deleteGame(@PathVariable Long id) {
        gameRepository.deleteById(id);

        return "redirect:/games";
    }

    // Muokkaa peliä, vain ADMINille ja MODERATORille
    @PreAuthorize("hasAnyRole('ADMIN', 'MODERATOR')")
    @GetMapping("/editGame/{id}")
    public String editGame(@PathVariable Long id, Model model) {
        Game game = gameRepository.findById(id).orElseThrow();
        
        // Muuttaa genre-oliot takaisin ID muotoon
        Set<Long> ids = game.getGenret().stream()
                            .map(Genre::getId)
                            .collect(Collectors.toSet());
        game.setGenretIds(ids);
        
        model.addAttribute("game", game);
        model.addAttribute("genres", genreRepository.findAll());

        return "editGame";
    }

    // Hae pelejä tietokannasta
    @GetMapping("/gameInfo")
    public String gameInfo(@RequestParam(required = false) String gameId, Model model) {
        
        // Pelit aakkosjärjestyksessä
        model.addAttribute("games", gameRepository.findAllByOrderByNimiAsc());

        // Säilyttää valinnan
        model.addAttribute("selectedGameId", gameId);

        // Tarkistetaan onko käyttäjä tehnyt hakua
        if (gameId != null) {

            if (gameId.isBlank()) {
                model.addAttribute("hakuError", "Valitse ensin peli");
            } else {
                Long id = Long.valueOf(gameId);
                Game selectedGame = gameRepository.findById(id).orElse(null);
                model.addAttribute("selectedGame", selectedGame);
            }
        }

        return "gameInfo";
    }     
  
}