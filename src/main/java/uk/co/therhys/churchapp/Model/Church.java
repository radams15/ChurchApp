package uk.co.therhys.churchapp.Model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.Fetch;

import java.util.Set;

@Entity
@Table(name="Church")
public class Church {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Getter
    @Setter
    private Long id;

    @Column
    @Getter
    private String name;

    @Column
    @Getter
    private double lat;

    @Column
    @Getter
    private double lon;

    @Column(name = "acny_id")
    @Getter
    private int acnyId;

//    @OneToMany
//    @Getter
//    @Setter
//    private Set<Log> logs;

    public Church() {}

    public Church(String name, double lat, double lon, int acnyId) {
        this.name = name;
        this.lat = lat;
        this.lon = lon;
        this.acnyId = acnyId;
    }

    public Church(String name, double lat, double lon) {
        this(name, lat, lon, 0);
    }

    @Override
    public String toString() {
        return String.format("Church[%d, %s, %f, %f, %d]", id, name, lat, lon, acnyId);
    }
}
