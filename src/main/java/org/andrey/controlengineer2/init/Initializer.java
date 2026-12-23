package org.andrey.controlengineer2.init;

import org.andrey.controlengineer2.dao.RoleDao;
import org.andrey.controlengineer2.entity.Role;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
public class Initializer implements CommandLineRunner {

    @Autowired
    private RoleDao roleDao;

    @Override
    @Transactional
    public void run(String... args) throws Exception {

        if (roleDao.findByName("ADMIN") == null) {
            roleDao.save(Role.builder().name("ADMIN").build());
        }
        if (roleDao.findByName("USER") == null) {
            roleDao.save(Role.builder().name("USER").build());
        }
        if (roleDao.findByName("INTERN") == null) {
            roleDao.save(Role.builder().name("INTERN").build());
        }
    }
}
