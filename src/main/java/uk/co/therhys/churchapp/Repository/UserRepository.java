package uk.co.therhys.churchapp.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import uk.co.therhys.churchapp.Model.User;

public interface UserRepository extends JpaRepository<User, String> {
    User findByUsername(String username);
}
