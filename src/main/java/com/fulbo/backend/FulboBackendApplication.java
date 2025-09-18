package com.fulbo.backend;

import com.fulbo.backend.services.PlayerService;
import com.fulbo.backend.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@SpringBootApplication
public class FulboBackendApplication implements CommandLineRunner {

	@Autowired
	private UserService userService;

	@Autowired
	private PlayerService playerService;

	@Autowired
	private BCryptPasswordEncoder bCryptPasswordEncoder;

	public static void main(String[] args) {
		SpringApplication.run(FulboBackendApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
/*
		User user = new User();
			user.setUsername("mauro");
			user.setPassword(bCryptPasswordEncoder.encode("12345"));
			user.setMail("mauroaxelt@gmail.com");
			user.setName("Mauro Axel");
			user.setLastname("Tedesco");
			user.setTelephone(1135712260L);

		Role role = new Role();
			role.setName("ROLE_ADMIN");

		UserRole userRole = new UserRole();
			userRole.setUser(user);
			userRole.setRole(role);

		Set<UserRole> userRoles = new HashSet<>();
			userRoles.add(userRole);

		User savedUser = userService.saveUser(user,userRoles);
		System.out.println("INICIO Usuario " + savedUser.toString()+ " guardado.");

		Player player = new Player();
			player.setPosition("DL");
			player.setMatchesPlayed(0);
			player.setMatchesWon(0);
			player.setMatchesLose(0);

		System.out.println("FLAG!!!!!! ANTES DE GUARDAR PLAYER");

		Player savedPlayer = playerService.addPlayer(player, savedUser.getId());

		System.out.println("FLAG!!!!!! DESPUES DE GUARDAR PLAYER");

		System.out.println("Player " + savedPlayer.toString()+ " guardado.");


		User user = new User();
			user.setUsername("sofia");
			user.setPassword(bCryptPasswordEncoder.encode("12345"));
			user.setMail("sofia@gmail.com");
			user.setName("Sofia Micaela");
			user.setLastname("Medina");
			user.setTelephone(212312234L);

		Role role = new Role();
			role.setName("ROLE_PLAYER");

		UserRole userRole = new UserRole();
			userRole.setUser(user);
			userRole.setRole(role);

		Set<UserRole> userRoles = new HashSet<>();
			userRoles.add(userRole);

		User savedUser = userService.saveUser(user,userRoles);
		System.out.println("INICIO Usuario " + savedUser.toString()+ " guardado.");

		Player player = new Player();
			player.setPosition("AR");
			player.setMatchesPlayed(0);
			player.setMatchesWon(0);
			player.setMatchesLose(0);

		System.out.println("FLAG!!!!!! ANTES DE GUARDAR PLAYER");

		Player savedPlayer = playerService.addPlayer(player, savedUser.getId());

		System.out.println("FLAG!!!!!! DESPUES DE GUARDAR PLAYER");

		System.out.println("Player " + savedPlayer.toString()+ " guardado.");





		User userOwner = userService.getUserById(1L);

		User userFriend = new User();
		userFriend.setId(2L);

		Set<User> listaAmigos = new LinkedHashSet<>();
		listaAmigos.add(userFriend);

		userOwner.setFriends(listaAmigos);

		userService.updateUser(userOwner);
*/

	}
}
