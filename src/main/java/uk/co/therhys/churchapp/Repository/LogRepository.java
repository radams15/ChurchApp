package uk.co.therhys.churchapp.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import uk.co.therhys.churchapp.Model.Log;

import java.util.List;
import java.util.Set;

public interface LogRepository extends JpaRepository<Log, Long> {
    Log findById(long id);
    List<Log> findByChurchId(long id);
    List<Log> findByUserUsername(String userName);
}
