package harjoitustyo.pelikirjasto.domain;

import java.time.LocalDate;

import org.springframework.format.annotation.DateTimeFormat;

import jakarta.persistence.Column;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class SignUpForm {

   // Käyttäjän käyttäjänimi, pakollinen, 3-25 merkkiä, uniikki
    @NotBlank (message = "Pakollinen kenttä")
    @Size(min = 3, max = 25, message = "Käyttäjänimen pituus on oltava 3-25 merkkiä")
    private String kayttajanimi = "";

    // Käyttäjän salasana, pakollinen, 8-25 merkkiä
    @NotBlank (message = "Pakollinen kenttä")
    @Size(min = 8, message = "Salasanan pituus on oltava vähintään 8 merkkiä")
    private String salasana = "";

    // Käyttäjän salasanan tarkistus, pakollinen, 8-25 merkkiä, sama kuin salasana
    @NotBlank (message = "Pakollinen kenttä")
    @Size(min = 8, message = "Salasanan pituus on oltava vähintään 8 merkkiä")
    private String salasanaCheck = "";

    // Käyttäjän etunimi, pakollinen
    @NotBlank (message = "Pakollinen kenttä")
    private String etunimi = "";

    // Käyttäjän sukunimi, pakollinen
    @NotBlank (message = "Pakollinen kenttä")
    private String sukunimi = "";

    // Käyttäjän syntymäaika, pakollinen, suomalainen muoto, pitää olla menneisyydessä
    @NotNull (message = "Pakollinen kenttä")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate syntymaaika = null;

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

    public String getSalasanaCheck() {
        return salasanaCheck;
    }

    public void setSalasanaCheck(String salasanaCheck) {
        this.salasanaCheck = salasanaCheck;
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

    @Override
    public String toString() {
        return "SignUpForm [kayttajanimi=" + kayttajanimi + ", salasana=" + salasana + ", salasanaCheck="
                + salasanaCheck + ", etunimi=" + etunimi + ", sukunimi=" + sukunimi + ", syntymaaika=" + syntymaaika
                + ", rooli=" + "]";
    }

}
