package org.andrey.controlengineer2.controller;

import org.andrey.controlengineer2.entity.User;
import org.andrey.controlengineer2.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class AdminController {

    private UserService userService;

    private BCryptPasswordEncoder encoder;

    public AdminController(UserService userService, BCryptPasswordEncoder encoder) {
        this.userService = userService;
        this.encoder = encoder;
    }

    @GetMapping(value = "/admin")
    public String housePage(@RequestParam(required = false) String email, ModelMap model){

        List<User> users = userService.fidByEmailOrAll(email);

        model.addAttribute("users", users);
        model.addAttribute("userCountAll", userService.findAll().size());
        model.addAttribute("userCount", users.size());
        model.addAttribute("searchEmail", email);

        return "admin";
    }

    @PostMapping(value = "/admin/delete")
    public String deleteUser(@RequestParam("id") Long id){
        userService.delete(id);
        return "redirect:/admin";
    }

    @PostMapping(value = "/admin/create")
    public String createUser(@RequestParam String name,
                             @RequestParam String lastname,
                             @RequestParam String email,
                             @RequestParam String password,
                             @RequestParam String role) {
        User userCreate = User.builder()
                .name(name)
                .lastName(lastname)
                .email(email)
                .roles(userService.assigningRole(role))
                .password(encoder.encode(password))
                .build();
        userService.save(userCreate);
        return "redirect:/admin";
    }

    @PostMapping(value = "/admin/edit")
    public String updateUser(@RequestParam Long id,
                             @RequestParam String name,
                             @RequestParam String lastname,
                             @RequestParam String email,
                             @RequestParam String role) {
        User userUpdate = User.builder().name(name).lastName(lastname).email(email).roles(userService.assigningRole(role)).build();
        userService.update(id, userUpdate);
        return "redirect:/admin";
    }

}
