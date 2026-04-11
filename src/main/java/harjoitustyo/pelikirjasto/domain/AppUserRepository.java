package harjoitustyo.pelikirjasto.domain;

import java.util.List;

import org.springframework.data.repository.CrudRepository;

public interface AppUserRepository extends CrudRepository<AppUser, Long> {
    // Automaattinen tietokantahaku käyttäjänimen perusteella
    AppUser findByKayttajanimi(String kayttajanimi);

    // Lista käyttäjistä roolin perusteella
    List<AppUser> findByRooli(Role rooli);
}