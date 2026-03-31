package harjoitustyo.pelikirjasto.domain;

import java.time.LocalDate;

import org.springframework.format.annotation.DateTimeFormat;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    
    private Long id;

    @NotBlank (message = "Pakollinen kenttä")
    private String kayttajanimi;

    @NotBlank (message = "Pakollinen kenttä")
    private String salasana;

    @NotBlank (message = "Pakollinen kenttä")
    private String etunimi;

    @NotBlank (message = "Pakollinen kenttä")
    private String sukunimi;

    @NotNull (message = "Pakollinen kenttä")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate syntymaaika;

    @NotBlank (message = "Pakollinen kenttä")
    private String rooli;

    public User() {
    }

    public User(String kayttajanimi, String salasana, String etunimi, String sukunimi, LocalDate syntymaaika, String rooli) {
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

    public void setSalasana(String salasana) {
        this.salasana = salasana;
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

    public String getRooli() {
        return rooli;
    }

    public void setRooli(String rooli) {
        this.rooli = rooli;
    }

    @Override
    public String toString() {
        return "User [id=" + id + ", kayttajanimi=" + kayttajanimi + ", salasana=" + salasana + ", etunimi=" + etunimi
                + ", sukunimi=" + sukunimi + ", syntymaaika=" + syntymaaika + ", rooli=" + rooli + "]";
    }

}
