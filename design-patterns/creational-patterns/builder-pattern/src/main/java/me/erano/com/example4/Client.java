package me.erano.com.example4;

import java.time.LocalDate;

import me.erano.com.example4.product.UserDTO;

//Director class
public class Client {
	
	public UserDTO buildUser(UserDTOBuilder builder,User user) {
		return builder
				.withFirstName(user.getFirstName())
				.withLastName(user.getLastName())
				.withBirthday(user.getBirthday())
				.withAddress(user.getAddress())
				.build();
	}
}
