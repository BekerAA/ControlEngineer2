package org.andrey.controlengineer2.dao;


import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jakarta.persistence.PersistenceContext;
import org.andrey.controlengineer2.entity.Role;
import org.andrey.controlengineer2.entity.User;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class UserDaoImpl implements UserDao{

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public void save(User user) {
        entityManager.persist(user);
    }

    @Override
    public void update(Long id, User newUser) {
        User user = findById(id);
        if (user != null){
            user.setName(newUser.getName());
            user.setLastName(newUser.getLastName());
            user.setEmail(newUser.getEmail());
            user.setRoles(newUser.getRoles());
        }
    }

    @Override
    public void updatePassword(Long id, String password) {
        User user = findById(id);
        if (user != null){
            user.setPassword(password);
        }
    }

    @Override
    public void delete(Long id) {
        User user = entityManager.find(User.class, id);
        if (user != null){
            entityManager.remove(user);
        }

    }

    @Override
    public User findById(Long id) {
        User user = entityManager.find(User.class, id);
        return user;

    }

    @Override
    public List<User> findAll() {
        return entityManager.createQuery("from User", User.class).getResultList();
    }

    @Override
    public Long userCount() {
        return entityManager.createQuery(
                "SELECT COUNT(u) FROM User u", Long.class
        ).getSingleResult();
    }

    @Override
    public User findByEmail(String email) {
        try {
            return entityManager.createQuery("from User where email = :email", User.class).setParameter("email", email).getSingleResult();
        } catch (NoResultException e){
            return null;
        }
    }

}
