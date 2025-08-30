package com.example.ops;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/")
    public String home() {
        // src/main/resources/templates/index.html 을 찾아서 보여줌
        return "index";
    }
}
