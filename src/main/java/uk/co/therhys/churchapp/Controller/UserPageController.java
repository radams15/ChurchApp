package uk.co.therhys.churchapp.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import uk.co.therhys.churchapp.Model.Log;
import uk.co.therhys.churchapp.Model.User;
import uk.co.therhys.churchapp.Repository.LogRepository;
import uk.co.therhys.churchapp.Repository.UserRepository;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/user")
class UserPageController {
    @Autowired
    private LogRepository logRepository;

    @Autowired
    private UserRepository userRepository;

    public User currentUser(Authentication authentication) {
        return userRepository.findByUsername(authentication.getName());
    }


    @GetMapping("logs")
    public String userLogs(Model model, Authentication authentication) {
        User user = currentUser(authentication);

        List<Log> logs = logRepository.findByUserUsername(user.getUsername())
                .stream()
                .sorted(Comparator.comparing(Log::getDate))
                .collect(Collectors.toList())
                .reversed();

        model.addAttribute("user", user);
        model.addAttribute("logs", logs);

        return "userLogs";
    }
}
