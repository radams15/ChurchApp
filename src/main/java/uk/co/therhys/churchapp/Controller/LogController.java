package uk.co.therhys.churchapp.Controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import uk.co.therhys.churchapp.Model.Church;
import uk.co.therhys.churchapp.Model.Log;
import uk.co.therhys.churchapp.Repository.ChurchRepository;
import uk.co.therhys.churchapp.Repository.LogRepository;

import java.util.List;
import java.util.Set;

@RestController
@RequestMapping("/log")
public class LogController {

    @Autowired
    LogRepository logRepository;

    @GetMapping
    public ResponseEntity<Set<Log>> getLogByChurchId(@RequestParam(name="churchId") long churchId) {
        try {
            Set<Log> logs = logRepository.findByChurchId(churchId);

            return new ResponseEntity<>(logs, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
