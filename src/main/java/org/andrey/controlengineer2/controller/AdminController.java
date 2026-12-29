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
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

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
                             @RequestParam String role,
                             RedirectAttributes redirectAttributes) {
        User userCreate = User.builder()
                .name(name)
                .lastName(lastname)
                .email(email)
                .roles(userService.assigningRole(role))
                .password(encoder.encode(password))
                .build();
        boolean statusSave = userService.save(userCreate);
        if (!statusSave){
            redirectAttributes.addFlashAttribute(
                    "errorMessage",
                    "Пользователь с таким Email уже существует!"
            );
            return "redirect:/admin";
        }
        return "redirect:/admin";
    }

    @PostMapping(value = "/admin/edit")
    public String updateUser(@RequestParam Long id,
                             @RequestParam String name,
                             @RequestParam String lastname,
                             @RequestParam String email,
                             @RequestParam String role,
                             RedirectAttributes redirectAttributes) {
        User userUpdate = User.builder()
                .name(name)
                .lastName(lastname)
                .email(email)
                .roles(userService.assigningRole(role))
                .build();
        boolean statusUpdate = userService.update(id, userUpdate);
        if (!statusUpdate) {
            redirectAttributes.addFlashAttribute(
                    "errorMessage",
                    "Пользователь с таким Email уже существует!"
            );
        } else {
            redirectAttributes.addFlashAttribute(
                    "successMessage",
                    "Данные пользователя успешно обновлены!"
            );
        }
        return "redirect:/admin";
    }

    @PostMapping("/admin/reset-password")
    public String updatePassword(@RequestParam Long id,
                                 @RequestParam String password,
                                 RedirectAttributes redirectAttributes) {

        boolean statusUpdatePassword = userService.updatePassword(
                id,
                encoder.encode(password)
        );

        if (!statusUpdatePassword) {
            redirectAttributes.addFlashAttribute(
                    "errorMessage",
                    "Пользователь не существует!"
            );
        } else {
            redirectAttributes.addFlashAttribute(
                    "successMessage",
                    "Пароль успешно обновлён!"
            );
        }

        return "redirect:/admin";
    }
}
