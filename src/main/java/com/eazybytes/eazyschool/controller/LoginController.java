package com.eazybytes.eazyschool.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Controller
public class LoginController {

    @RequestMapping(value = "/login", method = {RequestMethod.GET})
    public String displayLoginPage(@RequestParam(value = "error", required = false) String error,
    							   @RequestParam(value = "logout", required = false) String logout,
    							   Model model) {
    	
    	String errorMessage = "";
    	if(error != null) {
    		errorMessage = "Login failed, Credentials error.";
    	}else if(logout != null) {
    		errorMessage = "You are successfully logout";
    	}
    	
    	model.addAttribute("errorMessage", errorMessage);
    	
        return "login.html";
    }

}