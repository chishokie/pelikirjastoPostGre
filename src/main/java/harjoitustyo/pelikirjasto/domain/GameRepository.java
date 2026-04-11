package harjoitustyo.pelikirjasto.domain;

import java.util.List;

import org.springframework.data.repository.CrudRepository;

public interface GameRepository extends CrudRepository<Game, Long>{
    // Lista peleistä nimen perusteella A-Z
    List<Game> findAllByOrderByNimiAsc();
}