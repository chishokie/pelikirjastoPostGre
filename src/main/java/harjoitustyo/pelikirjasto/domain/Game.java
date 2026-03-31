package harjoitustyo.pelikirjasto.domain;

import java.time.LocalDate;

import org.springframework.format.annotation.DateTimeFormat;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import jakarta.persistence.Entity;

@Entity
public class Game {
    
    private Long id;

    @NotBlank (message = "Pakollinen kenttä")
    private String nimi;

    @NotBlank (message = "Pakollinen kenttä")
    private String kehittaja;

    @NotBlank (message = "Pakollinen kenttä")
    private String julkaisija;

    @NotBlank (message = "Pakollinen kenttä")
    private String genre;

    @NotNull (message = "Pakollinen kenttä")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate julkaisupaiva;

    public Game() {
    }

    public Game(String nimi, String kehittaja, String julkaisija, String genre, LocalDate julkaisupaiva) {
        this.nimi = nimi;
        this.kehittaja = kehittaja;
        this.julkaisija = julkaisija;
        this.genre = genre;
        this.julkaisupaiva = julkaisupaiva;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNimi() {
        return nimi;
    }

    public void setNimi(String nimi) {
        this.nimi = nimi;
    }

    public String getKehittaja() {
        return kehittaja;
    }

    public void setKehittaja(String kehittaja) {
        this.kehittaja = kehittaja;
    }

    public String getJulkaisija() {
        return julkaisija;
    }

    public void setJulkaisija(String julkaisija) {
        this.julkaisija = julkaisija;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public LocalDate getJulkaisupaiva() {
        return julkaisupaiva;
    }

    public void setJulkaisupaiva(LocalDate julkaisupaiva) {
        this.julkaisupaiva = julkaisupaiva;
    }

    @Override
    public String toString() {
        return "Game [id=" + id + ", nimi=" + nimi + ", kehittaja=" + kehittaja + ", julkaisija=" + julkaisija
                + ", genre=" + genre + ", julkaisupaiva=" + julkaisupaiva + "]";
    }

}
