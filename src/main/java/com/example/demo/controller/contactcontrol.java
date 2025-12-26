package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.demo.models.contactmodel;
import com.example.demo.service.serviceimpli.contactservimpli;

@Controller
@CrossOrigin(origins = "http://127.0.0.1:5501") 
public class contactcontrol {

    @Autowired 
    private contactservimpli cmi;

    @PostMapping("/addcontact")
    public String adddetails(contactmodel cm) {
        cmi.adding(cm);   
        return "redirect:http://127.0.0.1:5501/success.html";
    }
}