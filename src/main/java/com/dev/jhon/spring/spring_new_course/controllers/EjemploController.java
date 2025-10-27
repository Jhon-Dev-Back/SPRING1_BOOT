package com.dev.jhon.spring.spring_new_course.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;


@Controller
public class EjemploController {


    @GetMapping("/detalles")
    public String Info(){
        return "detalles_info";
    }
}
