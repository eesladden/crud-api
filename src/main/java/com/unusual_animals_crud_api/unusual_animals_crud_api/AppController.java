package com.unusual_animals_crud_api.unusual_animals_crud_api;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AppController {
    @GetMapping({"", "/", "/home"})
    public String home() {
        //handling for s.e.ErrorMvcAutoConfiguration$StaticView needed
        return "redirect:/animals";
    }
}
