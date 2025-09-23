package uk.co.therhys.churchapp.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/")
class HomePageController {

    @GetMapping
    public String home() {
        return "index";
    }
}
