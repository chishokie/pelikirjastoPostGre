package harjoitustyo.pelikirjasto.domain;

import java.util.List;

import org.springframework.data.repository.CrudRepository;

public interface GameRepository extends CrudRepository<Game, Long>{
    // Lista peleistä nimen perusteella A-Z
    List<Game> findAllByOrderByNimiAsc();

    // Lista peleistä nimen perusteella
    List<Game> findByNimi(String nimi);

    // Lista peleistä kehittäjän perusteella
    List<Game> findByKehittaja(String kehittaja);

    // Automaattinen tietokantahaku julkaisija perusteella
    Game findByJulkaisija(String julkaisija);

}