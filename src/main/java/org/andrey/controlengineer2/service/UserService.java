package org.andrey.controlengineer2.service;


import org.andrey.controlengineer2.entity.User;

import java.util.List;

public interface UserService {
    void save(User user);

    void update(Long id ,User newUser);

    void delete(Long id);

    User findByEmail(String email);

    List<User> findAll();

    List<User> fidByEmailOrAll(String email);
}
