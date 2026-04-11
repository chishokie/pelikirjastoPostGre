package harjoitustyo.pelikirjasto.domain;

import org.springframework.data.repository.CrudRepository;

public interface RoleRepository extends CrudRepository<Role, Long>{
    // Automaattinen tietokantahaku roolin nimen perusteella
    Role findByRoleName(String roleName);
}