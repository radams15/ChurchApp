package uk.co.therhys.churchapp.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import uk.co.therhys.churchapp.Model.Church;
import uk.co.therhys.churchapp.Repository.ChurchRepository;

@Controller
public class ChurchPageController {
    @Autowired
    ChurchRepository churchRepository;

    @GetMapping("/")
    public String church(@RequestParam(name="id") long id, Model model) {
        Church church = churchRepository.findById(id);

        System.out.println(church);

        if(church != null) {
            model.addAttribute("church", church);
            return "church";
        } else {
            return "404";
        }
    }
}
