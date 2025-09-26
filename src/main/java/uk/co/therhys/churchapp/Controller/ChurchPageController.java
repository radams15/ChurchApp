package uk.co.therhys.churchapp.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import uk.co.therhys.churchapp.Model.Church;
import uk.co.therhys.churchapp.Model.Log;
import uk.co.therhys.churchapp.Repository.ChurchRepository;
import uk.co.therhys.churchapp.Repository.LogRepository;

import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/church")
public class ChurchPageController {
    @Autowired
    ChurchRepository churchRepository;

    @Autowired
    private LogRepository logRepository;

    @GetMapping("by-id")
    public String church(@RequestParam(name="id") long id, Model model) {
        Church church = churchRepository.findById(id);

        if(church != null) {
            List<Log> logs = logRepository.findByChurchId(church.getId())
                    .stream()
                    .sorted(Comparator.comparing(Log::getDate))
                    .collect(Collectors.toList())
                    .reversed();

            model.addAttribute("church", church);
            model.addAttribute("logs", logs);

            Log log = new Log("", Date.from(Instant.now()), church, null);
            model.addAttribute("log", log);
            return "church";
        } else {
            return "404";
        }
    }

    @GetMapping("search")
    public String search(@RequestParam(name="q") String query, Model model) {
        List<Church> churches = churchRepository.findByNameStartingWith(query);

        model.addAttribute("churches", churches);

        return "churchSearch";
    }

    @GetMapping
    public String allChurches() {
        return "allChurches";
    }

    @GetMapping("my")
    public String myChurches() {
        return "myChurches";
    }
}
