package harjoitustyo.pelikirjasto.web;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

import harjoitustyo.pelikirjasto.domain.Game;
import harjoitustyo.pelikirjasto.domain.GameRepository;
import harjoitustyo.pelikirjasto.domain.User;
import harjoitustyo.pelikirjasto.domain.UserRepository;
import harjoitustyo.pelikirjasto.domain.LoginForm;

@Controller
public class GameController {
    
    private final GameRepository gameRepository;
    private final UserRepository userRepository;

    public GameController(GameRepository gameRepository, UserRepository userRepository) {
        this.gameRepository = gameRepository;
        this.userRepository = userRepository;
    }

    @GetMapping({"/", "/home"})
    public String home(@RequestParam(name = "nimi", required = false) String etunimi, Model model) {
        model.addAttribute("etunimi", etunimi);
        return "home";
    }

    @GetMapping("/games")
    public String gameList(Model model) { 
        model.addAttribute("games", gameRepository.findAll());
        return "games" ;
    }
    
    @GetMapping("/addGame")
    public String addGameForm(Model model) {
        model.addAttribute("game", new Game());
        return "addGame";
    }

   @PostMapping("/saveGame")
    public String saveGame(@Valid @ModelAttribute Game game, BindingResult bindingResult) {

        if (bindingResult.hasErrors()) {
            return "addGame";
        }

        gameRepository.save(game);
        return "redirect:/games";
    }

    @GetMapping("/deleteGame/{id}")
    public String deleteGame(@PathVariable Long id) {
        gameRepository.deleteById(id);
        return "redirect:/games";
    }

    @GetMapping("/editGame/{id}")
    public String editGame(@PathVariable Long id, Model model) {
        Game game = gameRepository.findById(id).orElseThrow();
        model.addAttribute("game", game);
        return "editGame";
    }

    @GetMapping("/gameInfo")
    public String gameInfo(Model model) {
        model.addAttribute("games", gameRepository.findAll());
        return "gameInfo";
    }

    @GetMapping("/users")
    public String users(Model model) {
        model.addAttribute("users", userRepository.findAll());
        return "users";
    }

    @GetMapping("/editUser/{id}")
        public String editUser(@PathVariable Long id, Model model) {
        model.addAttribute("user", userRepository.findById(id).orElseThrow());
        return "editUser";
    }

    @PostMapping("/saveUser")
    public String saveUser(@Valid @ModelAttribute User user, BindingResult result) {
        if (result.hasErrors()) {
            return "editUser";
        }

        userRepository.save(user);
        return "redirect:/users";
    }

    @GetMapping("/signup")
    public String signUpForm(Model model) {
        model.addAttribute("user", new User());
        return "signUp";
    }

    @PostMapping("/register")
    public String registerUser(@Valid @ModelAttribute User user, BindingResult result) {
        if (result.hasErrors()) {
            return "signUp";
        }

        userRepository.save(user);
        return "redirect:/home";
    }

    @GetMapping("/signin")
    public String signIn(Model model) {
        model.addAttribute("loginForm", new LoginForm());
        return "signIn";
    }

    @PostMapping("/login")
    public String login(@Valid @ModelAttribute("loginForm") LoginForm form,
                        BindingResult result,
                        Model model) {

        if (result.hasErrors()) {
            return "signIn";
        }

        for (User user : userRepository.findAll()) {
            if (user.getKayttajanimi().equals(form.getKayttajanimi())
                    && user.getSalasana().equals(form.getSalasana())) {
                return "redirect:/home";
            }
        }

        model.addAttribute("loginError", "Unohditko salasanasi?");
        return "signIn";
    }

    @GetMapping("/index")
    public String index() {
        return "index";
    }

    @GetMapping("/logout")
    public String logout() {
        return "redirect:/index";
    }
  
}
