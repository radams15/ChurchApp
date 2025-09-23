package uk.co.therhys.churchapp.Model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.springframework.cglib.core.Local;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.time.LocalDate;
import java.time.LocalDateTime;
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
    @Setter
    private String message;

    @Column
    @Getter
    @Setter
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date date;

    @Getter
    @ManyToOne
    @JoinColumn(name="church_id", nullable=false)
    @Setter
    private Church church;

    @ManyToOne
    @JoinColumn(name="user_id", nullable=false)
    @Setter
    @Getter
    private User user;

    public Log() {

    }

    public Log(String message, Date date, Church church, User user) {
        this.message = message;
        this.date = date;
        this.church = church;
    }
}
