package harjoitustyo.pelikirjasto;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import jakarta.transaction.Transactional;

import harjoitustyo.pelikirjasto.domain.Role;
import harjoitustyo.pelikirjasto.domain.RoleRepository;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@Transactional
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
class RoleRepositoryTests {

    @Autowired
    private RoleRepository roleRepository;

    // Etsitään roolia nimen perusteella ja verrataan ID:hen
    @Test
    public void findByRoleNameShouldReturnRole() {
        Role role = roleRepository.findByRoleName("ADMIN");
        assertThat(role).isNotNull();
        assertThat(role.getId()).isEqualTo(3);
    }

    // Luodaan uusi rooli
    @Test
    public void createNewRole() {
        Role role = new Role("KISSA");
        roleRepository.save(role);
        assertThat(role.getId()).isNotNull();
    }

    // Poistetaan rooli
    @Test
    public void deleteRole() {
        Role role = roleRepository.findByRoleName("USER");
        roleRepository.delete(role);
        Role deletedRole = roleRepository.findByRoleName("USER");
        assertThat(deletedRole).isNull();
    }

}