package harjoitustyo.pelikirjasto;

import java.time.LocalDate;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import jakarta.transaction.Transactional;

import harjoitustyo.pelikirjasto.domain.AppUser;
import harjoitustyo.pelikirjasto.domain.AppUserRepository;

import harjoitustyo.pelikirjasto.domain.RoleRepository;
import harjoitustyo.pelikirjasto.domain.Role;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@Transactional
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
class AppUserRepositoryTests {

    @Autowired
    private AppUserRepository userRepository;

    @Autowired
    private RoleRepository roleRepository;

    // Etsitään käyttäjä käyttäjänimen perusteella ja verrataan etunimeen
    @Test
    public void findByUsernameShouldReturnUser() {
        AppUser user = userRepository.findByKayttajanimi("admin");
        assertThat(user).isNotNull();
        assertThat(user.getEtunimi()).isEqualTo("Matti");
    }

    // Luodaan uusi käyttäjä ja rooli
    @Test
    public void createNewUser() {
        Role role = new Role("TESTROLE");
        roleRepository.save(role);
        AppUser user = new AppUser("testuser", "password", "Test", "User", LocalDate.of(2000, 11, 11), role);
        userRepository.save(user);
        assertThat(user.getId()).isNotNull();
    }
    
    // Poistetaan käyttäjä
    @Test
    public void deleteUser() {
        Role role = new Role("TESTROLE");
        roleRepository.save(role);
        AppUser user = new AppUser("testuser", "password", "Test", "User", LocalDate.of(2000, 11, 11), role);
        userRepository.save(user);

        userRepository.delete(user);
        AppUser deletedUser = userRepository.findByKayttajanimi("testuser");
        assertThat(deletedUser).isNull();
    }

}