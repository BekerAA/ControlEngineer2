package org.andrey.controlengineer2.dao;


import org.andrey.controlengineer2.entity.User;

import java.util.List;

public interface UserDao {

    void save(User user);

    void update(Long id ,User newUser);

    void updatePassword(Long id , String password);

    void delete(Long id);

    User findById(Long id);

    List<User> findAll();

    Long userCount();

    User findByEmail(String email);


}
