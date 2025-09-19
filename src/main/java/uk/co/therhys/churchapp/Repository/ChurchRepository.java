package uk.co.therhys.churchapp.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import uk.co.therhys.churchapp.Model.Church;

import java.util.List;

public interface ChurchRepository extends JpaRepository<Church, Long> {
    Church findById(long id);
    List<Church> findByNameStartingWith(String name);
}
