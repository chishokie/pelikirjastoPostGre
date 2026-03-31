package harjoitustyo.pelikirjasto;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import harjoitustyo.pelikirjasto.domain.Game;
import harjoitustyo.pelikirjasto.domain.GameRepository;
import harjoitustyo.pelikirjasto.domain.User;
import harjoitustyo.pelikirjasto.domain.UserRepository;

import java.time.LocalDate;

@SpringBootApplication
public class PelikirjastoApplication {

	private static final Logger log = LoggerFactory.getLogger(PelikirjastoApplication.class);

	public static void main(String[] args) {
		SpringApplication.run(PelikirjastoApplication.class, args);
	}

	@Bean public CommandLineRunner demo(GameRepository gameRepository, UserRepository userRepository) {
		return (args) -> {
			log.info("");
			gameRepository.save(new Game(
				"PEAK",
				"Team PEAK",
				"Aggro Crab, Landfall",
				"Multiplayer",
				LocalDate.of(2025, 6, 16)));

			gameRepository.save(new Game(
				"Stardew Valley",
				"ConcernedApe",
				"ConcernedApe",
				"Farming Sim",
				LocalDate.of(2016, 2, 26)));

			gameRepository.save(new Game(
				"Raft",
				"Redbeet Interactive",
				"Axolot Games",
				"Survival",
				LocalDate.of(2022, 6, 20)));

        	gameRepository.save(new Game(
				"R.E.P.O.",
				"semiwork",
				"semiwork",
				"Multiplayer",
				LocalDate.of(2025, 2, 26)));

			gameRepository.save(new Game(
				"Little Nightmares",
				"Tarsier Studios",
				"BANDAI NAMCO Entertainment",
				"Horror",
				LocalDate.of(2017, 4, 28)));

			gameRepository.save(new Game(
				"Little Nightmares II",
				"Tarsier Studios",
				"BANDAI NAMCO Entertainment",
				"Horror",
				LocalDate.of(2021, 2, 11)));

			gameRepository.save(new Game(
				"Counter-Strike 2",
				"Valve",
				"Valve",
				"Shooting",
				LocalDate.of(2012, 8, 21)));

			gameRepository.save(new Game(
				"Apex Legends™",
				"Respawn",
				"Electronic Arts",
				"Shooting",
				LocalDate.of(2020, 11, 5)));

			gameRepository.save(new Game(
				"Stray",
				"BlueTwelve Studio",
				"Annapurna Interactive",
				"Adventure",
				LocalDate.of(2022, 7, 19)));

			gameRepository.save(new Game(
				"Unpacking",
				"Witch Beam",
				"Balor Games",
				"Singleplayer",
				LocalDate.of(2021, 11, 2)));

			gameRepository.save(new Game(
				"Portal",
				"Valve",
				"Valve",
				"Puzzle",
				LocalDate.of(2007, 10, 10)));

			gameRepository.save(new Game(
				"Portal 2",
				"Valve",
				"Valve",
				"Puzzle",
				LocalDate.of(2011, 4, 19)));

			gameRepository.save(new Game(
				"Hello Kitty Island Adventure",
				"Sunblink",
				"Sunblink",
				"Adventure",
				LocalDate.of(2025, 1, 30)));

			gameRepository.save(new Game(
				"Lethal Company",
				"Zeekerss",
				"Zeekerss",
				"Multiplayer",
				LocalDate.of(2023, 10, 24)));

			gameRepository.save(new Game(
				"The Planet Crafter",
				"Miju Games",
				"Miju Games",
				"Survival",
				LocalDate.of(2024, 4, 10)));

			gameRepository.save(new Game(
				"The Forest",
				"Endnight Games Ltd",
				"Endnight Games Ltd",
				"Survival",
				LocalDate.of(2018, 4, 30)));

			gameRepository.save(new Game(
				"Sons Of The Forest",
				"Endnight Games Ltd",
				"Newnight",
				"Survival",
				LocalDate.of(2024, 2, 22)));

			gameRepository.save(new Game(
				"Valheim",
				"Iron Gate AB",
				"Coffee Stain Publishing",
				"Survival",
				LocalDate.of(2021, 2, 2)));





			userRepository.save(new User(
    			"admin1",
    			"salasana1",
				"Matti",
    			"Meikäläinen",
    			LocalDate.of(2000, 1, 1),
    			"ADMIN"));

			userRepository.save(new User(
    			"user2",
				"salasana2",
    			"Maija",
    			"Mehiläinen",
    			LocalDate.of(1995, 5, 20),
    			"USER"));
			
			userRepository.save(new User(
				"user3",
				"salasana3",
				"Eero",
				"Esimerkki",
				LocalDate.of(1998, 3, 15),
				"USER"));

			userRepository.save(new User(
				"user4",
				"salasana4",
				"Anna",
				"Virtanen",
				LocalDate.of(1992, 7, 22),
				"USER"));

			userRepository.save(new User(
				"user5",
				"salasana5",
				"Jussi",
				"Korhonen",
				LocalDate.of(2001, 11, 5),
				"USER"));

			userRepository.save(new User(
				"user6",
				"salasana6",
				"Liisa",
				"Nieminen",
				LocalDate.of(1996, 4, 30),
				"USER"));

			userRepository.save(new User(
				"admin2",
				"salasana7",
				"Kaisa",
				"Salonen",
				LocalDate.of(1988, 2, 27),
				"ADMIN"));


			log.info("");
			for (Game game : gameRepository.findAll()) {
				log.info(game.toString());
			}
			for (User user : userRepository.findAll()) {
    			log.info(user.toString());
			}
		};
	}

}
