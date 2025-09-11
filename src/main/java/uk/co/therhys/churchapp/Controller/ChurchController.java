package uk.co.therhys.churchapp.Controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import uk.co.therhys.churchapp.Model.Church;
import uk.co.therhys.churchapp.Repository.ChurchRepository;

import java.util.List;

@RestController
@RequestMapping("/church")
public class ChurchController {

    @Autowired
    ChurchRepository churchRepository;

    @GetMapping("")
    public ResponseEntity<List<Church>> getAllChurches() {
        try {
            List<Church> churches = churchRepository.findAll();

            return new ResponseEntity<>(churches, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
