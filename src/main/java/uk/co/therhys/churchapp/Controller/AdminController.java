package uk.co.therhys.churchapp.Controller;

import org.antlr.v4.runtime.misc.LogManager;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import uk.co.therhys.churchapp.Model.Church;
import uk.co.therhys.churchapp.Repository.ChurchRepository;

@Controller
@RequestMapping("/admin")
public class AdminController {
    @Autowired
    ChurchRepository churchRepository;

    @PreAuthorize("hasAuthority(ROLE_ADMINISTRATOR)")
    @PostMapping("/church/add")
    public ResponseEntity<String> addChurch(
            @RequestParam(name = "name") String name,
            @RequestParam(name = "lat") Double lat,
            @RequestParam(name = "lon") Double lon,
            Authentication authentication
    ) {
        try {
            System.out.println(authentication.getAuthorities());

            churchRepository.save(new Church(name, lat, lon));

            return new ResponseEntity<>(String.format("Added church '%s' @ [%f, %f]", name, lat, lon), HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>("Error: " + e.getMessage(), HttpStatus.UNAUTHORIZED);
        }
    }

    @GetMapping("/church/add")
    public String userLogs(Model model, Authentication authentication) {
        return "addChurch";
    }
}
