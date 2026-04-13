package harjoitustyo.pelikirjasto.domain;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;


@Entity
@Table(name = "roles")
public class Role {
    // Roolin id, tietokanta generoi
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "role_id", nullable = false, updatable = false)
    private Long id;

    // Roolin nimi, pakollinen, uniikki
    @Column(name = "role_name", unique = true, nullable = false)
    @NotBlank (message = "Pakollinen kenttä")
    private String roleName;

    // OneToMany suhde käyttäjiin
    @JsonIgnoreProperties("role")
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "rooli")
    private List<AppUser> users;

    // Getterit, setterit ja toString
    public Role() {
    }
    
    public Role(String roleName) {
        this.roleName = roleName;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getRoleName() {
        return roleName;
    }

    public void setRoleName(String roleName) {
        this.roleName = roleName;
    }

    public List<AppUser> getUsers() {
        return users;
    }

    public void setUsers(List<AppUser> users) {
        this.users = users;
    }

    @Override
    public String toString() {
        return "Role [id=" + id + ", roleName=" + roleName + "]";
    }  

}