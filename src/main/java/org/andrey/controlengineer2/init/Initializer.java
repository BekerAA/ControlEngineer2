package org.andrey.controlengineer2.init;

import org.andrey.controlengineer2.dao.RoleDao;
import org.andrey.controlengineer2.dao.UserDao;
import org.andrey.controlengineer2.entity.Role;
import org.andrey.controlengineer2.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;

@Component
public class Initializer implements CommandLineRunner {

    @Autowired
    private RoleDao roleDao;

    @Autowired
    private UserDao userDao;

    @Autowired
    private BCryptPasswordEncoder encoder;

    @Override
    @Transactional
    public void run(String... args) throws Exception {

        if (roleDao.findByName("ADMIN") == null) {
            roleDao.save(Role.builder().name("ADMIN").build());
        }
        if (roleDao.findByName("USER") == null) {
            roleDao.save(Role.builder().name("USER").build());
        }
        if(userDao.findByEmail("admin@gmail.com") == null){
            User admin = User.builder()
                    .name("admin")
                    .lastName("admin")
                    .email("admin@gmail.com")
                    .password(encoder.encode("admin"))
                    .roles(new HashSet<>())
                    .build();
            admin.getRoles().add(roleDao.findByName("ADMIN"));
            admin.getRoles().add(roleDao.findByName("USER"));
            userDao.save(admin);
        }
        if(userDao.findByEmail("user@gmail.com") == null){
            User admin = User.builder()
                    .name("user")
                    .lastName("user")
                    .email("user@gmail.com")
                    .password(encoder.encode("user"))
                    .roles(new HashSet<>())
                    .build();
            admin.getRoles().add(roleDao.findByName("USER"));
            userDao.save(admin);
        }


    }
}
