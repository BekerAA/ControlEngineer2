package org.andrey.controlengineer2;

import org.andrey.controlengineer2.entity.User;
import org.andrey.controlengineer2.entity.noEntity.Role;
import org.andrey.controlengineer2.service.UserService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
class ControlEngineer2ApplicationTests {

	@Autowired
	UserService userService;

	@Test
	public void createUserBulder(){
		try {
			User userTest = User.builder().name("Hatalia").lastName("Pushkov").email("h.pushkov@vodokomfort.ru").role(Role.ADMIN).build();
			System.out.println("Пользователь создан " + userTest.toString() );
		} catch (Exception e){
			System.out.println("Неправильная создание пользователя");
		}
	}

	@Test
	public void saveUser(){
		User userTest = User.builder().name("Andrey").lastName("Pushkov").email("a.pushkov@vodokomfort.ru").role(Role.ADMIN).build();
		userService.save(userTest);
		System.out.println("Пользователь сохранен: ОК!");
	}

	@Test
	public void updateUser(){
		User userTest = User.builder().name("Andrey").lastName("Mashinin").email("a.mashinin@vodokomfort.ru").role(Role.ADMIN).build();
		userService.update(1L, userTest);
		System.out.println("Пользователь сохранен: ОК!");
	}

	@Test
	public void deleteUser(){
		userService.delete(1L);
		System.out.println("Пользователь удален: ОК!");
	}

	@Test
	public void getAllUsers(){
		List<User> userList = userService.findAll();
		for (int i = 0; i < userList.size() ; i++) {
			User user = userList.get(i);
			System.out.println(user.toString());
		}

	}

}
