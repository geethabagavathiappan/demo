package com.myproject.demo.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MainController {
    @RequestMapping(value="/calculate", method= RequestMethod.POST)
    public String calculate() {
        return "1001";
    }
}
