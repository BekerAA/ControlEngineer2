package org.andrey.controlengineer2.dao;

import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jakarta.persistence.PersistenceContext;
import org.andrey.controlengineer2.entity.Role;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public class RoleDaoImpl implements RoleDao{

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public void save(Role role) {
        entityManager.persist(role);
    }

    @Override
    public void delete(Long id) {
        Role role = entityManager.find(Role.class, id);
        if (role != null){
            entityManager.remove(role);
        }
    }

    @Override
    public Role findById(Long id) {
        Role role = entityManager.find(Role.class, id);
        return role;
    }

    @Override
    public Role findByName(String name) {
        try {
            return entityManager.createQuery("from Role where name = :name", Role.class).setParameter("name", name).getSingleResult();
        } catch (NoResultException e){
            return null;
        }
    }

    @Override
    public List<Role> findAll() {
        return entityManager.createQuery("from Role", Role.class).getResultList();
    }
}
