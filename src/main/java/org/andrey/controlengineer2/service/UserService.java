package org.andrey.controlengineer2.service;


import org.andrey.controlengineer2.entity.Role;
import org.andrey.controlengineer2.entity.User;

import java.util.List;
import java.util.Set;

public interface UserService {

    User createUser(String name, String lastname, String email, String password, String role);

    boolean save(User user);

    boolean update(Long id ,User newUser);

    boolean updatePassword(Long id, String password);

    void delete(Long id);

    User findByEmail(String email);

    List<User> findAll();

    Long userCount();

    List<User> fidByEmailOrAll(String email);

    Set<Role> assigningRole(String role);


}
