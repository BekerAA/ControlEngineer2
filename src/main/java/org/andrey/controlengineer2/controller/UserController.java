package org.andrey.controlengineer2.controller;

import org.andrey.controlengineer2.entity.User;
import org.andrey.controlengineer2.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class UserController {

    @GetMapping(value = "/user")
    public String housePage(@AuthenticationPrincipal User user, ModelMap map){
        map.addAttribute("user", user);
        return "user";
    }

}
