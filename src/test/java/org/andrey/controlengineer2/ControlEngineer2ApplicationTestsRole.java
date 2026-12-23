package org.andrey.controlengineer2;


import org.andrey.controlengineer2.dao.RoleDao;
import org.andrey.controlengineer2.dao.UserDao;
import org.andrey.controlengineer2.entity.Role;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@SpringBootTest
class ControlEngineer2ApplicationTestsRole {


    //------------------------------
    //Сохранение данных - УСПЕШНО
    //Удаление данных - УСПЕШНО
    //Поиск по наименнованию - УСПЕШНО
    //Поиск по id - УСПЕШНО
    //Выгрузка всех данных - УСПЕШНО
    //------------------------------

    @Autowired
    private RoleDao roleDao;

    void saveRole(String name){
        Role roleTest = Role.builder().name(name).build();
        roleDao.save(roleTest);
        System.out.println("Сохранение пользователя: УСПЕШНО!");
    }

    void deleteRole(Long id){
        roleDao.delete(id);
        System.out.println("Удаление пользователя: УСПЕШНО!");
    }
    @Test
    @Transactional
    void saveAndDeleteRole(){
        String name = "ADMIN";
        saveRole(name);
        Role role = roleDao.findByName(name);
        System.out.println(role.toString());
        deleteRole(role.getId());
    }

    @Test
    @Transactional
    void saveAndSaveRole(){
        String name = "ADMIN";
        saveRole(name);
        Role role = roleDao.findByName(name);
        System.out.println(role.toString());
        try{
            saveRole(name);
        } catch (Exception e){
            System.out.println("Такой пользователь уже был раннее создан");
        }
        deleteRole(role.getId());
    }

    @Test
    @Transactional
    void saveAndFindByID(){
        String name = "ADMIN";
        saveRole(name);
        Role role = roleDao.findByName(name);
        System.out.println(role.toString());
        Role role1 = roleDao.findById(role.getId());
        System.out.println("Поиск по id: УСПЕШНО");
        System.out.println(role1);
        deleteRole(role1.getId());
    }

    @Test
    @Transactional
    void findByALL(){
        String admin = "ADMIN";
        String user = "USER";
        String intern = "INTERN";
        saveRole(admin);
        saveRole(user);
        saveRole(intern);
        List<Role> listAllRole = roleDao.findAll();
        System.out.println(listAllRole);

    }


}
