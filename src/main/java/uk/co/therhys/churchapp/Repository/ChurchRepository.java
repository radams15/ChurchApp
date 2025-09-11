package uk.co.therhys.churchapp.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import uk.co.therhys.churchapp.Model.Church;

public interface ChurchRepository extends JpaRepository<Church, Long> {
    Church findById(long id);
}
