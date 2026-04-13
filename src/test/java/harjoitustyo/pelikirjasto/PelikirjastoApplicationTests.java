package harjoitustyo.pelikirjasto;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import harjoitustyo.pelikirjasto.web.GameController;
import harjoitustyo.pelikirjasto.web.RestGameController;
import harjoitustyo.pelikirjasto.web.RestUserController;
import harjoitustyo.pelikirjasto.web.UserController;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
class PelikirjastoApplicationTests {

	@Autowired
	private GameController gameController;

	@Autowired
	private RestGameController restGameController;

	@Autowired
	private UserController userController;

	@Autowired
	private RestUserController restUserController;

	@Test
	void contextLoads() {
	}

	// Smoke testit
	@Test
	public void gameControllerLoad() throws Exception {
		assertThat(gameController).isNotNull();
	}

	@Test
	public void restGameControllerLoad() throws Exception {
		assertThat(restGameController).isNotNull();
	}

	@Test
	public void userControllerLoad() throws Exception {
		assertThat(userController).isNotNull();
	}

	@Test
	public void restUserControllerLoad() throws Exception {
		assertThat(restUserController).isNotNull();
	}

}
