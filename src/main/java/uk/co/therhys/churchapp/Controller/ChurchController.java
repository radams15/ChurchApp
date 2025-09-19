package uk.co.therhys.churchapp.Controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import uk.co.therhys.churchapp.Model.Church;
import uk.co.therhys.churchapp.Repository.ChurchRepository;

import java.util.List;

@RestController
@RequestMapping("/api/church")
public class ChurchController {

    @Autowired
    ChurchRepository churchRepository;

    @GetMapping
    public ResponseEntity<Iterable<Church>> getAllChurches() {
        try {
            Iterable<Church> churches = churchRepository.findAll();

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
