package harjoitustyo.pelikirjasto.domain;

import org.springframework.data.repository.CrudRepository;

public interface GenreRepository extends CrudRepository<Genre, Long>{
    // Automaattinen tietokantahaku genren nimen perusteella
    Genre findByGenreName(String genreName);
}