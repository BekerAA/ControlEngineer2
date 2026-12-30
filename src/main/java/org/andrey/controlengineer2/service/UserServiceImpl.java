package org.andrey.controlengineer2.service;


import org.andrey.controlengineer2.dao.RoleDao;
import org.andrey.controlengineer2.dao.UserDao;
import org.andrey.controlengineer2.entity.Role;
import org.andrey.controlengineer2.entity.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

@Service
public class UserServiceImpl implements UserService, UserDetailsService {

    private UserDao userDao;

    private RoleDao roleDao;

    private PasswordEncoder encoder;

    public UserServiceImpl(UserDao userDao, RoleDao roleDao, PasswordEncoder encoder) {
        this.userDao = userDao;
        this.roleDao = roleDao;
        this.encoder = encoder;
    }

    @Override
    public User createUser(String name, String lastname, String email, String password, String role) {
        User user = User.builder()
                .name(name)
                .lastName(lastname)
                .email(email)
                .password(encoder.encode(password))
                .roles(assigningRole(role))
                .build();
        return user;
    }

    @Override
    @Transactional
    public boolean save(User user) {
        String email = user.getEmail();
        if (userDao.findByEmail(email) == null){
            userDao.save(user);
            return true;
        } else {
           return false;
        }

    }

    @Override
    @Transactional
    public boolean update(Long id, User newUser) {
        String email = newUser.getEmail();
        User user = userDao.findByEmail(email);
        if (user == null ) {
            userDao.update(id, newUser);
            return true;
        } else {
            if (user.getId().equals(id)){
                userDao.update(id, newUser);
                return true;
            }
            return false;
        }
    }

    @Override
    @Transactional
    public boolean updatePassword(Long id, String password) {
        User user = userDao.findById(id);
        if (user != null){
            userDao.updatePassword(id, encoder.encode(password));
            return true;
        }
        return false;
    }

    @Override
    @Transactional
    public void delete(Long id) {
        userDao.delete(id);
    }

    @Override
    @Transactional(readOnly = true)
    public User findByEmail(String email) {
        return userDao.findByEmail(email);
    }

    @Override
    @Transactional(readOnly = true)
    public List<User> findAll() {
        return userDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Long userCount() {
        return userDao.userCount();
    }

    @Override
    @Transactional(readOnly = true)
    public List<User> fidByEmailOrAll(String email) {

        List<User> users;

        if(email != null && email != ""){
            users = new ArrayList<>();
            User userSearchEmail = userDao.findByEmail(email);

            if(userSearchEmail != null) {
                users.add(userSearchEmail);
            }
        } else {
            users = userDao.findAll();
        }
        return users;
    }

    @Override
    public Set<Role> assigningRole(String role) {
        Set<Role> roles = new HashSet<>();
        roles.add(roleDao.findByName("USER"));
        if ("ADMIN".equals(role)){
            roles.add(roleDao.findByName("ADMIN"));
        }
        return roles;
    }

    @Override
    @Transactional(readOnly = true)
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return Optional.ofNullable(userDao.findByEmail(username))
                .orElseThrow(() -> new UsernameNotFoundException("Failed to retrieve user: " + username));
    }
}
