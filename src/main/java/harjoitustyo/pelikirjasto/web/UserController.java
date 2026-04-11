package harjoitustyo.pelikirjasto.web;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.validation.BindingResult;

import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import harjoitustyo.pelikirjasto.domain.AppUser;
import harjoitustyo.pelikirjasto.domain.AppUserRepository;
import harjoitustyo.pelikirjasto.domain.RoleRepository;
import harjoitustyo.pelikirjasto.domain.SignUpForm;

import jakarta.validation.Valid;

@Controller
public class UserController {

    private final AppUserRepository userRepository;
    private final RoleRepository roleRepository;
    private final BCryptPasswordEncoder passwordEncoder;

    public UserController(AppUserRepository userRepository, RoleRepository roleRepository, BCryptPasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // Lista käyttäjistä
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/users")
    public String users(Model model) {
        model.addAttribute("users", userRepository.findAll());
        
        return "users";
    }

    // Muokkaa käyttäjää
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/editUser/{id}")
    public String editUser(@PathVariable("id") Long id, Model model) {
        model.addAttribute("user", userRepository.findById(id).orElse(new AppUser()));
        model.addAttribute("roles", roleRepository.findAll());

        return "editUser";
    }

    // Tallennetaan muokattu käyttäjä
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/saveUser")
    public String saveUser(@Valid @ModelAttribute AppUser user, BindingResult result, Model model) {
        
        // Hakee olemassa olevaa käyttäjää
        AppUser existing = userRepository.findById(user.getId()).orElse(null);
        
        if (existing == null) {
            return "redirect:/users";
        }

        // Tarkistaa onko syntymäaika tulevaisuudessa
        if (user.getSyntymaaika() != null &&
            user.getSyntymaaika().isAfter(java.time.LocalDate.now())) {

            model.addAttribute("user", user);
            model.addAttribute("roles", roleRepository.findAll());
            model.addAttribute("syntymaaikaError", "Syntymäaika ei voi olla tulevaisuudessa");

            return "editUser";
        }
        
        // Päivittää tiedot
        existing.setKayttajanimi(user.getKayttajanimi());
        existing.setEtunimi(user.getEtunimi());
        existing.setSukunimi(user.getSukunimi());
        existing.setSyntymaaika(user.getSyntymaaika());
        existing.setRooli(user.getRooli());

        // Vaihdetaan salasana jos uusi on annettu 
        if (user.getSalasana() != null && !user.getSalasana().isBlank()) {
            existing.setSalasana(passwordEncoder.encode(user.getSalasana()));
        }

        if (user.getRooli() == null ||
            user.getRooli().getRoleName() == null ||
            user.getRooli().getRoleName().isBlank()) {

            model.addAttribute("roles", roleRepository.findAll());
            model.addAttribute("user", user);
            model.addAttribute("rooliError", "Valitse rooli");

            return "editUser";
        }

        userRepository.save(existing);

        return "redirect:/users";
    }

    // Poistetaan käyttäjä
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/deleteUser/{id}")
    public String deleteUser(@PathVariable Long id) {
        userRepository.deleteById(id);

        return "redirect:/users";
    }

    // Luo tili
    @GetMapping("/signup")
    public String signUpForm(Model model) {
        
        // Uusi lomake
        if (!model.containsAttribute("signupform")) {
            model.addAttribute("signupform", new SignUpForm());
        }

        return "signUp";
    }

    // Rekisteröinti
    @PostMapping("/register")
    public String registerUser(@Valid @ModelAttribute("signupform") SignUpForm signUpForm, BindingResult result, Model model) {
        


        // Tarkistaa onko käyttäjänimi uniikki
        if (userRepository.findByKayttajanimi(signUpForm.getKayttajanimi()) != null) {
            model.addAttribute("signupform", signUpForm);
            result.rejectValue("kayttajanimi", "err.kayttajanimi", "Käyttäjänimi on jo olemassa");
        }

        // Tarkistaa täsmäävätkö salasanat
        if (!signUpForm.getSalasana().equals(signUpForm.getSalasanaCheck())) {
            model.addAttribute("signupform", signUpForm);
            result.rejectValue("salasanaCheck", "err.salasanaCheck", "Salasanat eivät täsmää");
        }

        // Tarkistaa onko syntymäaika tulevaisuudessa
        if (signUpForm.getSyntymaaika() != null &&
            signUpForm.getSyntymaaika().isAfter(java.time.LocalDate.now())) {

            result.rejectValue("syntymaaika", "error.syntymaaika", "Syntymäaika ei voi olla tulevaisuudessa");

            model.addAttribute("signupform", signUpForm);

            return "signUp";
        }

        // Jos virheitä -> takaisin
        if (result.hasErrors()) {
            return "signUp";
        }

        // Cryptaa salasanan ja tallentaa
        BCryptPasswordEncoder bc = new BCryptPasswordEncoder();

        AppUser newUser = new AppUser();
        newUser.setKayttajanimi(signUpForm.getKayttajanimi());
        newUser.setSalasana(bc.encode(signUpForm.getSalasana()));
        newUser.setEtunimi(signUpForm.getEtunimi());
        newUser.setSukunimi(signUpForm.getSukunimi());
        newUser.setSyntymaaika(signUpForm.getSyntymaaika());
        newUser.setRooli(roleRepository.findByRoleName("USER"));
        
        userRepository.save(newUser);

        return "redirect:/index?success";
    }

    // Sisään kirjautuminen
    @GetMapping("/signin")
    public String signin(@RequestParam(required = false) String error, @RequestParam(required = false) String logout, Model model) {
        // "Väärä käyttäjänimi tai salasana" viesti
        if (error != null) {
            model.addAttribute("signInError", "Väärä käyttäjänimi tai salasana");
        }

        return "signIn";
    }

    // Aloitus näyttö
    @GetMapping("/index")
    public String index(@RequestParam(required = false) String logout, @RequestParam(required = false) String success, Model model) {
        
        // "Sinut on kirjattu ulos" viesti
        if (logout != null) {
            model.addAttribute("signOutMessage", "Sinut on kirjattu ulos");
        }

        // "Tili luotu onnistuneesti" viesti
        if (success != null) {
            model.addAttribute("tiliLuotuMessage", "Tili luotu onnistuneesti");
        }

        return "index";
    }

}
