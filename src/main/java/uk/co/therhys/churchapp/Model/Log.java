package uk.co.therhys.churchapp.Model;

import jakarta.persistence.*;
import lombok.Getter;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.Date;
import java.util.List;

@Entity
@Table(name="Log")
public class Log {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Getter
    private Long id;

    @Column
    @Getter
    private String message;

    @Column
    @Getter
    private Date date;

    @Getter
    @ManyToOne
    @JoinColumn(name="church_id", nullable=false)
    private Church church;

    public Log() {

    }

    public Log(String message, Date date, Church church) {
        this.message = message;
        this.date = date;
        this.church = church;
    }
}
