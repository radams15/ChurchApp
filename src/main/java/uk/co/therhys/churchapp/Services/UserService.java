package uk.co.therhys.churchapp.Services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import uk.co.therhys.churchapp.Model.User;
import uk.co.therhys.churchapp.Repository.UserRepository;

@Service
public class UserService implements UserDetailsService {

    @Autowired
    private UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userRepository.findByUsername(username);

        if(user == null)
            throw new UsernameNotFoundException(username);

        return user;
    }

    public String create(String username, String password, String role) {
        User user = new User(username, password, role);

        userRepository.save(user);

        return "Create Successfully !";
    }

}
