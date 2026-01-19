package com.example.revision;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class file1 {
    @GetMapping("/")
    public String rev(){
        return ("This is revision of day1");
    }
    @GetMapping("/home")
    public String name(){
        return ("This is Home Page");
    }
    @GetMapping("/about")
    public String about(){
        return ("This is About Page");
    }
}
