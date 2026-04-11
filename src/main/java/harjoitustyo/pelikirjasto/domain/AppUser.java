package harjoitustyo.pelikirjasto.domain;

import java.time.LocalDate;
import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Size;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "user_table")
public class AppUser {
    // Käyttäjän id, tietokanta generoi
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "user_id", nullable = false, updatable = false)
    private Long id;

    // Käyttäjän käyttäjänimi, pakollinen, 3-25 merkkiä, uniikki
    @NotBlank (message = "Pakollinen kenttä")
    @Size(min = 3, max = 25, message = "Käyttäjänimen pituus on oltava 3-25 merkkiä")
    @Column(name = "kayttajanimi", nullable = false, unique = true)
    private String kayttajanimi;

    // Käyttäjän salasana, pakollinen, 8-25 merkkiä
    @NotBlank (message = "Pakollinen kenttä")
    @Size(min = 8, message = "Salasanan pituus on oltava vähintään 8 merkkiä")
    @Column(name = "salasana", nullable = false)
    private String salasana;

    // Käyttäjän etunimi, pakollinen
    @NotBlank (message = "Pakollinen kenttä")
    @Column(name = "etunimi", nullable = false)
    private String etunimi;

    // Käyttäjän sukunimi, pakollinen
    @NotBlank (message = "Pakollinen kenttä")
    @Column(name = "sukunimi", nullable = false)
    private String sukunimi;

    // Käyttäjän syntymäaika, pakollinen, suomalainen muoto, pitää olla menneisyydessä
    @NotNull (message = "Pakollinen kenttä")
    @Column(name = "syntymaaika", nullable = false)
    @Past(message = "Syntymäaika ei voi olla tulevaisuudessa")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate syntymaaika;

    // Käyttäjän rooli, pakollinen ja ManyToOne suhde rooleihin
    @JsonIgnoreProperties("users")
    @NotNull(message = "Rooli on pakollinen")
    @ManyToOne
    @JoinColumn(name = "role_id", nullable = false)
    private Role rooli;

    // Getterit, setterit ja toString
    public AppUser() {
    }

    public AppUser(String kayttajanimi, String salasana, String etunimi, String sukunimi, LocalDate syntymaaika, Role rooli) {
        this.kayttajanimi = kayttajanimi;
        this.salasana = salasana;
        this.etunimi = etunimi;
        this.sukunimi = sukunimi;
        this.syntymaaika = syntymaaika;
        this.rooli = rooli;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getKayttajanimi() {
        return kayttajanimi;
    }

    public void setKayttajanimi(String kayttajanimi) {
        this.kayttajanimi = kayttajanimi;
    }

    public String getSalasana() {
        return salasana;
    }

    public void setSalasana(String salasanaHash) {
        this.salasana = salasanaHash;
    }

    public String getEtunimi() {
        return etunimi;
    }

    public void setEtunimi(String etunimi) {
        this.etunimi = etunimi;
    }

    public String getSukunimi() {
        return sukunimi;
    }

    public void setSukunimi(String sukunimi) {
        this.sukunimi = sukunimi;
    }

    public LocalDate getSyntymaaika() {
        return syntymaaika;
    }

    public void setSyntymaaika(LocalDate syntymaaika) {
        this.syntymaaika = syntymaaika;
    }

    public Role getRooli() {
        return rooli;
    }

    public void setRooli(Role rooli) {
        this.rooli = rooli;
    }

    @Override
    public String toString() {
        return "AppUser [id=" + id + ", kayttajanimi=" + kayttajanimi + ", salasana=" + salasana + ", etunimi=" + etunimi
                + ", sukunimi=" + sukunimi + ", syntymaaika=" + syntymaaika + ", rooli=" + rooli + "]";
    }

}