package org.andrey.controlengineer2.dao;

import org.andrey.controlengineer2.entity.Role;
import org.andrey.controlengineer2.entity.User;

import java.util.List;

public interface RoleDao {

    void save(Role role);

    void delete(Long id);

    Role findById(Long id);

    Role findByName(String name);

    List<Role> findAll();

}
