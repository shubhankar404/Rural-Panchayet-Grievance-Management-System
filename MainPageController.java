package com.index.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class MainPageController {

    @GetMapping("/index")
    public String showHomePage() {
        return "index";  
    }
    
//    @GetMapping("/user/register")
//    public String userRegister()
//    {
//    	return "userRegister";
//    }
//    
    @GetMapping("/user/login")
    public String userlogin()
    {
    	return "userLogin";
    }
  
    @GetMapping("/admin/login")
    public String adminlogin()
    {
    	return "adminLogin";
    }
   
}