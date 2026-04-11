package harjoitustyo.pelikirjasto.domain;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.format.annotation.DateTimeFormat;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import jakarta.persistence.Transient;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;

@Entity
public class Game {
    // Pelin id, generoituu automaattisesti
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "game_id")
    private Long id;

    // Pelin nimi, pakollinen
    @NotBlank (message = "Pakollinen kenttä")
    private String nimi;

    // Pelin kehittäjä, pakollinen
    @NotBlank (message = "Pakollinen kenttä")
    private String kehittaja;

    // Pelin julkaisija, pakollinen
    @NotBlank (message = "Pakollinen kenttä")
    private String julkaisija;

    // Pelin julkaisupäivä, pakollinen, suomalainen muoto
    @NotNull (message = "Pakollinen kenttä")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate julkaisupaiva;

    // ManyToMany suhde genreihin ja välitaulu
    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
        name = "game_genre",
        joinColumns = @JoinColumn(name = "game_id"),
        inverseJoinColumns = @JoinColumn(name = "genre_id")
    )
    
    private Set<Genre> genret = new HashSet<>();

    @Transient
    private Set<Long> genretIds = new HashSet<>();


    // Getterit, setterit ja toString
    public Game() {
    }

    public Game(String nimi, String kehittaja, String julkaisija, LocalDate julkaisupaiva) {
        this.nimi = nimi;
        this.kehittaja = kehittaja;
        this.julkaisija = julkaisija;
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

    public LocalDate getJulkaisupaiva() {
        return julkaisupaiva;
    }

    public void setJulkaisupaiva(LocalDate julkaisupaiva) {
        this.julkaisupaiva = julkaisupaiva;
    }

    public Set<Genre> getGenret() {
        return genret;
    }

    public void setGenret(Set<Genre> genret) {
        this.genret = genret;
    }

    public String getGenretNames() {
        return genret.stream()
                     .map(Genre::getGenreName)
                     .sorted()
                     .collect(Collectors.joining(", "));
    }

    public Set<Long> getGenretIds() {
        return genretIds;
    }

    public void setGenretIds(Set<Long> genretIds) {
        this.genretIds = genretIds;
    }

    @Override
    public String toString() {
        return "Game [id=" + id + ", nimi=" + nimi + ", kehittaja=" + kehittaja + ", julkaisija=" + julkaisija
                + ", genret=" + genret + ", julkaisupaiva=" + julkaisupaiva + "]";
    }

}