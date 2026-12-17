package com.project2.sagar;


import org.springframework.boot.autoconfigure.condition.ConditionalOnNotWarDeployment;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ControllerClass {
    @GetMapping("/getpage")
    public String getPage(){
        return "demo";
    }
}
