package com.atmosstore.example;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/")
    public String mainPage() {
        return "main"; // src/main/resources/templates/main.html 호출
    }

    @GetMapping("/cozy")
    public String cozyPage() {
        return "cozy"; // src/main/resources/templates/cozy.html 호출
    }

    @GetMapping("/hip")
    public String hipPage() {
        return "hip"; // src/main/resources/templates/hip.html 호출
    }
}
