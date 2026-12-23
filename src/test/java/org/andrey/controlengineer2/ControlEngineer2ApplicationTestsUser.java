package org.andrey.controlengineer2;

import org.andrey.controlengineer2.dao.RoleDao;
import org.andrey.controlengineer2.dao.UserDao;
import org.andrey.controlengineer2.entity.User;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;

@SpringBootTest
public class ControlEngineer2ApplicationTestsUser {

    @Autowired
    private UserDao userDao;

    @Autowired
    private RoleDao roleDao;

    void saveUser(User user){
        userDao.save(user);
        System.out.println("Сохранение пользователя: УСПЕШНО!");
    }

    void deleteUser(Long id){
        userDao.delete(id);
        System.out.println("Удаление пользователя: УСПЕШНО!");
    }

    @Test
    @Transactional
    void saveAndDeleteUser(){
        User userTest = User.builder()
                .name("Andrey")
                .lastName("Pushkov")
                .email("andrey.pushkov.99@bk.ru")
                .password("1455555")
                .roles(new HashSet<>())
                .build();
        userTest.getRoles().add(roleDao.findByName("ADMIN"));
        userTest.getRoles().add(roleDao.findByName("USER"));
        userTest.getRoles().add(roleDao.findByName("INTERN"));
        saveUser(userTest);
        User user = userDao.findByEmail("andrey.pushkov.99@bk.ru");
        System.out.println(user.toString());
        deleteUser(user.getId());
    }


}
