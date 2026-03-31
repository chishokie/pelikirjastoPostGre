package harjoitustyo.pelikirjasto.domain;

import jakarta.validation.constraints.NotBlank;

public class LoginForm {

    @NotBlank(message = "Pakollinen kenttä")
    private String kayttajanimi;

    @NotBlank(message = "Pakollinen kenttä")
    private String salasana;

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
}