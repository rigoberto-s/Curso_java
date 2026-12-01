package com.devtalleres.tu_cv_spring_boot.cv.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.devtalleres.tu_cv_spring_boot.cv.model.Person;

@RequestMapping("/cv")
@Controller 
public class CvController {

    @GetMapping("/home")
    public String index(ModelMap model){
        Person person  = new Person("Rigoberto","Sanchez","Desarrollador de software");
        model.addAttribute("name","Gabriel");
        model.addAttribute("persona",person);
        return "index";
    }


}
