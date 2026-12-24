package org.andrey.controlengineer2.service;


import org.andrey.controlengineer2.dao.UserDao;
import org.andrey.controlengineer2.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
public class UserServiceImpl implements UserService{

    @Autowired
    private UserDao userDao;

    @Override
    @Transactional
    public void save(User user) {
        userDao.save(user);
    }

    @Override
    @Transactional
    public void update(Long id, User newUser) {
        userDao.update(id, newUser);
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
    public List<User> fidByEmailOrAll(String email) {

        List<User> users;

        if(email != null){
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
}
