package uk.co.therhys.churchapp.Controller;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import uk.co.therhys.churchapp.Model.Church;
import uk.co.therhys.churchapp.Model.Log;
import uk.co.therhys.churchapp.Model.User;
import uk.co.therhys.churchapp.Repository.ChurchRepository;
import uk.co.therhys.churchapp.Repository.LogRepository;
import uk.co.therhys.churchapp.Repository.UserRepository;

import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/church")
public class ChurchController {

    @Autowired
    ChurchRepository churchRepository;

    @Autowired
    LogRepository logRepository;

    @Autowired
    UserRepository userRepository;

    @GetMapping
    public ResponseEntity<Iterable<Church>> getAllChurches() {
        try {
            Iterable<Church> churches = churchRepository.findAll();

            return new ResponseEntity<>(churches, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    public User currentUser(Authentication authentication) {
        return userRepository.findByUsername(authentication.getName());
    }


    @Data
    @AllArgsConstructor
    public static class ChurchVisit {
        @Getter
        private Church church;

        @Getter
        @DateTimeFormat(pattern = "yyyy-MM-dd")
        private Date visitDate;
    }

    @GetMapping("visited")
    public ResponseEntity<List<ChurchVisit>> getVisitedChurches(Authentication authentication) {
        try {
            List<Log> logs = logRepository.findByUserUsername(currentUser(authentication).getUsername());

            List<ChurchVisit> churches = logs.stream().map(
                        log -> new ChurchVisit(
                                churchRepository
                                .findById(log.getChurch().getId())
                                    .orElseThrow(), log.getDate()
                        )
                    )
                    .collect(Collectors.toList()
            );

            return new ResponseEntity<>(churches, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/by-id")
    public ResponseEntity<Church> getChurchById(@RequestParam(name = "id") Long id) {
        try {
            Church church = churchRepository.findById(id).orElseThrow();

            return new ResponseEntity<>(church, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/search")
    public ResponseEntity<List<Church>> searchChurches(@RequestParam(name = "q") String query) {
        try {
            List<Church> churches = churchRepository.findByNameStartingWith(query);

            return new ResponseEntity<>(churches, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
