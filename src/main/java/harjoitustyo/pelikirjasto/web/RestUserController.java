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

import harjoitustyo.pelikirjasto.domain.AppUser;
import harjoitustyo.pelikirjasto.domain.AppUserRepository;

@RestController
@PreAuthorize("hasAnyRole('ADMIN')")
public class RestUserController {
    private final AppUserRepository userRepository;


    public RestUserController(AppUserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // Käyttäjien listaus
    @PreAuthorize("hasAnyRole('ADMIN')")
    @GetMapping("/userlist")
    public Iterable<AppUser> findAllUsers() {
        return userRepository.findAll();
    }

    // Tietyn käyttäjän listaus
    @PreAuthorize("hasAnyRole('ADMIN')")
    @GetMapping("/userlist/{id}")
    public Optional<AppUser> findById(@PathVariable("id") Long id) {
        return userRepository.findById(id);
    }

    // Lisää käyttäjä
    @PreAuthorize("hasAnyRole('ADMIN')")
    @PostMapping("/userlist")
    public AppUser saveUser(@RequestBody AppUser user) {
        return userRepository.save(user);
    }

    // Muokkaa käyttäjää
    @PreAuthorize("hasAnyRole('ADMIN')")
    @PutMapping("/userlist/{id}")
    public AppUser saveEditedUser(@RequestBody AppUser editedUser, @PathVariable Long id) {
        editedUser.setId(id);
        return userRepository.save(editedUser);
    }

    // Poista käyttäjä
    @PreAuthorize("hasAnyRole('ADMIN')")
    @DeleteMapping("/userlist/{id}")
    public Iterable<AppUser> deleteUser(@PathVariable Long id) {
        userRepository.deleteById(id);
        return userRepository.findAll();
    }
}
