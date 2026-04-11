package harjoitustyo.pelikirjasto.service;

import org.springframework.stereotype.Service;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.core.authority.AuthorityUtils;

import harjoitustyo.pelikirjasto.domain.AppUser;
import harjoitustyo.pelikirjasto.domain.AppUserRepository;

@Service
public class UserDetailServiceImpl implements UserDetailsService {

    private final AppUserRepository repository;

    public UserDetailServiceImpl(AppUserRepository appUserRepository) {
        this.repository = appUserRepository;
    }

    @Override
    // Haetaan käyttäjä tietokannasta kirjautumisessa
    public UserDetails loadUserByUsername(String kayttajanimi) throws UsernameNotFoundException {
        AppUser curruser = repository.findByKayttajanimi(kayttajanimi);

        if (curruser == null) {
            throw new UsernameNotFoundException("User not found");
        }

        // Luodaan User-olio
        UserDetails user = new org.springframework.security.core.userdetails.User(kayttajanimi, curruser.getSalasana(),
            AuthorityUtils.createAuthorityList("ROLE_" + curruser.getRooli().getRoleName()));
        return user;
    }
}
