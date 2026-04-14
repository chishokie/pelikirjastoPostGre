package harjoitustyo.pelikirjasto;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import org.springframework.transaction.annotation.Transactional;

import harjoitustyo.pelikirjasto.domain.Game;
import harjoitustyo.pelikirjasto.domain.GameRepository;
import harjoitustyo.pelikirjasto.domain.AppUser;
import harjoitustyo.pelikirjasto.domain.AppUserRepository;
import harjoitustyo.pelikirjasto.domain.Role;
import harjoitustyo.pelikirjasto.domain.RoleRepository;
import harjoitustyo.pelikirjasto.domain.Genre;
import harjoitustyo.pelikirjasto.domain.GenreRepository;

import java.time.LocalDate;

@SpringBootApplication
public class PelikirjastoApplication {
	
	// Log kommentteja varten
	private static final Logger log = LoggerFactory.getLogger(PelikirjastoApplication.class);

	public static void main(String[] args) {
		SpringApplication.run(PelikirjastoApplication.class, args);
	}

	/* @Bean
	@Transactional
	public CommandLineRunner demo(GameRepository gameRepository, AppUserRepository userRepository, RoleRepository roleRepository, GenreRepository genreRepository) {
		return (args) -> {

			// Luodaan roolit
			Role userRole = new Role("USER");
			Role moderatorRole = new Role("MODERATOR");
			Role adminRole = new Role("ADMIN");

			// Tallennetaan roolit tietokantaan
			roleRepository.save(userRole);
			roleRepository.save(moderatorRole);
			roleRepository.save(adminRole);

			// Luodaan genret
			Genre multiplayer = new Genre("Multiplayer");
			Genre farmingSim = new Genre("Farming Sim");
			Genre survival = new Genre("Survival");
			Genre horror = new Genre("Horror");
			Genre shooting = new Genre("Shooting");
			Genre adventure = new Genre("Adventure");
			Genre singleplayer = new Genre("Singleplayer");
			Genre puzzle = new Genre("Puzzle");

			// Tallennetaan genret tietokantaan
			genreRepository.save(multiplayer);
			genreRepository.save(farmingSim);
			genreRepository.save(survival);
			genreRepository.save(horror);
			genreRepository.save(shooting);
			genreRepository.save(adventure);
			genreRepository.save(singleplayer);
			genreRepository.save(puzzle);

			// Luodaan pelit, lisätään genre/genret ja tallennetaan tietokantaan
			Game peak = new Game(
				"PEAK",
				"Team PEAK",
				"Aggro Crab, Landfall",
				LocalDate.of(2025, 6, 16));
			peak.getGenret().add(multiplayer);
			gameRepository.save(peak);

			Game stardew = new Game(
				"Stardew Valley",
				"ConcernedApe",
				"ConcernedApe",
				LocalDate.of(2016, 2, 26));
			stardew.getGenret().add(farmingSim);
			gameRepository.save(stardew);

			Game raft = new Game(
				"Raft",
				"Redbeet Interactive",
				"Axolot Games",
				LocalDate.of(2022, 6, 20));
			raft.getGenret().add(survival);
			raft.getGenret().add(multiplayer);
			raft.getGenret().add(adventure);
			gameRepository.save(raft);

			Game repo = new Game(
				"R.E.P.O.",
				"semiwork",
				"semiwork",
				LocalDate.of(2025, 2, 26));
			repo.getGenret().add(multiplayer);
			repo.getGenret().add(horror);
			gameRepository.save(repo);

			Game littleNightmares = new Game(
				"Little Nightmares",
				"Tarsier Studios",
				"BANDAI NAMCO Entertainment",
				LocalDate.of(2017, 4, 28));
			littleNightmares.getGenret().add(horror);
			littleNightmares.getGenret().add(singleplayer);
			gameRepository.save(littleNightmares);

			Game littleNightmares2 = new Game(
				"Little Nightmares II",
				"Tarsier Studios",
				"BANDAI NAMCO Entertainment",
				LocalDate.of(2021, 2, 11));
			littleNightmares2.getGenret().add(horror);
			littleNightmares2.getGenret().add(singleplayer);		
			gameRepository.save(littleNightmares2);

			Game cs2 = new Game(
				"Counter-Strike 2",
				"Valve",
				"Valve",
				LocalDate.of(2012, 8, 21));
			cs2.getGenret().add(shooting);
			gameRepository.save(cs2);

			Game apex = new Game(
				"Apex Legends™",
				"Respawn",
				"Electronic Arts",
				LocalDate.of(2020, 11, 5));
			apex.getGenret().add(shooting);
			gameRepository.save(apex);

			Game stray = new Game(
				"Stray",
				"BlueTwelve Studio",
				"Annapurna Interactive",
				LocalDate.of(2022, 7, 19));
			stray.getGenret().add(adventure);
			stray.getGenret().add(singleplayer);
			gameRepository.save(stray);

			Game unpacking = new Game(
				"Unpacking",
				"Witch Beam",
				"Balor Games",
				LocalDate.of(2021, 11, 2));
			unpacking.getGenret().add(singleplayer);
			gameRepository.save(unpacking);

			Game portal = new Game(
				"Portal",
				"Valve",
				"Valve",
				LocalDate.of(2007, 10, 10));
			portal.getGenret().add(puzzle);
			portal.getGenret().add(singleplayer);
			gameRepository.save(portal);

			Game portal2 = new Game(
				"Portal 2",
				"Valve",
				"Valve",
				LocalDate.of(2011, 4, 19));
			portal2.getGenret().add(puzzle);
			portal2.getGenret().add(multiplayer);
			gameRepository.save(portal2);

			Game helloKitty = new Game(
				"Hello Kitty Island Adventure",
				"Sunblink",
				"Sunblink",
				LocalDate.of(2025, 1, 30));
			helloKitty.getGenret().add(adventure);
			gameRepository.save(helloKitty);

			Game lethalCompany = new Game(
				"Lethal Company",
				"Zeekerss",
				"Zeekerss",
				LocalDate.of(2023, 10, 24));
			lethalCompany.getGenret().add(multiplayer);
			lethalCompany.getGenret().add(horror);
			gameRepository.save(lethalCompany);

			Game planetCrafter = new Game(
				"The Planet Crafter",
				"Miju Games",
				"Miju Games",
				LocalDate.of(2024, 4, 10));
			planetCrafter.getGenret().add(survival);
			planetCrafter.getGenret().add(multiplayer);
			planetCrafter.getGenret().add(adventure);
			gameRepository.save(planetCrafter);

			Game forest = new Game(
				"The Forest",
				"Endnight Games Ltd",
				"Endnight Games Ltd",
				LocalDate.of(2018, 4, 30));
			forest.getGenret().add(survival);
			forest.getGenret().add(multiplayer);
			forest.getGenret().add(adventure);

			gameRepository.save(forest);

			Game sonsForest = new Game(
				"Sons Of The Forest",
				"Endnight Games Ltd",
				"Newnight",
				LocalDate.of(2024, 2, 22));
			sonsForest.getGenret().add(survival);
			sonsForest.getGenret().add(multiplayer);
			sonsForest.getGenret().add(adventure);
			gameRepository.save(sonsForest);

			Game valheim = new Game(
				"Valheim", 
				"Iron Gate AB",
				"Coffee Stain Publishing",
				LocalDate.of(2021, 2, 2));
			valheim.getGenret().add(survival);
			valheim.getGenret().add(multiplayer);
			valheim.getGenret().add(adventure);
			gameRepository.save(valheim);



			// Luodaan käyttäjät ja tallennetaan tietokantaan
			userRepository.save(new AppUser(
    			"admin",
    			"$2a$10$080j4KyO4tw/egbGiOYf1OODOSpbCmzH4Cae0CoSiFHEH9iDrGY3i",
				"Matti",
    			"Meikäläinen",
    			LocalDate.of(2000, 1, 1),
    			adminRole));

			userRepository.save(new AppUser(
    			"admin2",
				"$2a$10$nnLQ3KnBh80elNdWOWhmJ.cOth9ebvOykRMvm7fY4a5GTqjgK2eya",
    			"Maija",
    			"Mehiläinen",
    			LocalDate.of(1995, 5, 20),
    			adminRole));
			
			userRepository.save(new AppUser(
				"moderator",
				"$2a$10$EaoaUTp22vpxKGEwLCU5NO5661G.FHHgntivxrRoQ8oihWX9A9Cfq",
				"Eero",
				"Esimerkki",
				LocalDate.of(1998, 3, 15),
				moderatorRole));

			userRepository.save(new AppUser(
				"moderator2",
				"$2a$10$0DbEr1jlob5jLT.L1vtfYOvJ.tc7jYHnbvPr1WFCm4FACK173cN/y",
				"Anna",
				"Virtanen",
				LocalDate.of(1992, 7, 22),
				moderatorRole));

			userRepository.save(new AppUser(
				"user",
				"$2a$10$f/7.03/7hhkqDaleZ4d3P.yVeJQQKguhBBELfDwGF8iu1VI/Yz7/C",
				"Jussi",
				"Korhonen",
				LocalDate.of(2001, 11, 5),
				userRole));

			userRepository.save(new AppUser(
				"user2",
				"$2a$10$bPnby6djjh2T85qm83M/yus295OSJUKZyfUymRVtsQbQsMbM9s8ci",
				"Liisa",
				"Nieminen",
				LocalDate.of(1996, 4, 30),
				userRole));



			// Haetaan kaikki pelit ja tulostetaan logiin
			log.info("haetaan kaikki games");
			for (Game game : gameRepository.findAll()) {
				log.info(game.toString());
			}


			// Haetaan kaikki käyttäjät ja tulostetaan logiin
			log.info("haetaan kaikki users");
			for (AppUser user : userRepository.findAll()) {
    			log.info(user.toString());
			}
		};
	} */
}