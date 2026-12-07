package org.andrey.controlengineer2.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HouseController {

    @GetMapping(value = "/")
    public String housePage(ModelMap map){
        return "house";
    }
}
