package com.sidbackend.project1;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
/// org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestMapping;


@RestController
@RequestMapping("/me")
public class Stu {
    @GetMapping("/api1")
    public String api(){
        return "This is my api";
    }
     @GetMapping("/api2")
    public String api2(){
        return "This is my api2";
    }
     @GetMapping("/api3")
    public String api3(){
        return "This is my api3";
    }

 
    
}
