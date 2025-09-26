package uk.co.therhys.churchapp.Controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;
import uk.co.therhys.churchapp.Model.Church;
import uk.co.therhys.churchapp.Model.Log;
import uk.co.therhys.churchapp.Model.User;
import uk.co.therhys.churchapp.Repository.ChurchRepository;
import uk.co.therhys.churchapp.Repository.LogRepository;
import uk.co.therhys.churchapp.Repository.UserRepository;

import java.util.Date;
import java.util.List;
import java.util.Set;

@RestController
@RequestMapping("/api/log")
public class LogController {

    @Autowired
    LogRepository logRepository;

    @Autowired
    private UserRepository userRepository;

    @GetMapping("by-id")
    public ResponseEntity<List<Log>> getLogByChurchId(@RequestParam(name="churchId") long churchId) {
        try {
            List<Log> logs = logRepository.findByChurchId(churchId);

            return new ResponseEntity<>(logs, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    public User currentUser(Authentication authentication) {
        return userRepository.findByUsername(authentication.getName());
    }

    @GetMapping
    public ResponseEntity<List<Log>> getAllLogs(Authentication authentication) {
        try {
            List<Log> logs = logRepository.findByUserUsername(currentUser(authentication).getUsername());

            return new ResponseEntity<>(logs, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping
    public ModelAndView addLog(@ModelAttribute Log log, Authentication authentication) {
        try {
            log.setUser(currentUser(authentication));

            Log savedLog = logRepository.save(log);

            return new ModelAndView("redirect:/church/by-id?id=" + savedLog.getChurch().getId());
        } catch (Exception e) {
            return new ModelAndView("redirect:/404");
        }
    }

    @PostMapping("delete")
    public ModelAndView deleteLog(@RequestParam(name="id") Long logId, @RequestParam(name="from") String fromAddr, Authentication authentication) {
        try {
            Log log = logRepository.findById(logId).orElseThrow();

            if(log.getUser().getUsername().equals(currentUser(authentication).getUsername())) {
                logRepository.deleteById(logId);
                return new ModelAndView("redirect:" + fromAddr);
            }
            return new ModelAndView("error");
        } catch (Exception e) {
            return new ModelAndView("redirect:/404");
        }
    }
}
