package harjoitustyo.pelikirjasto.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "genres")
public class Genre {
    // Genren id, tietokanta generoi
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "genre_id", nullable = false, updatable = false)
    private Long id;
    
    // Genren nimi, pakollinen, uniikki
    @Column(name = "genre_name", unique = true, nullable = false)
    @NotBlank (message = "Pakollinen kenttä")
    private String genreName;

    // Getterit, setterit ja toString
    public Genre() {
    }

    public Genre(String genreName) {
        this.genreName = genreName;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getGenreName() {
        return genreName;
    }

    public void setGenreName(String genreName) {
        this.genreName = genreName;
    }

    @Override
    public String toString() {
        return "Genre [id=" + id + ", genreName=" + genreName + "]";
    }

}