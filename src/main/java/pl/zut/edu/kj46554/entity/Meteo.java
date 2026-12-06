package pl.zut.edu.kj46554.entity;

import jakarta.persistence.*;
import java.util.Date;

@Entity
public class Meteo {

    @Id
    @GeneratedValue
    private Long id;

    @ManyToOne
    private Location location;

    @Temporal(TemporalType.DATE)
    private Date date;

    private Double celsius;

    public Long getId() { return id; }

    public Location getLocation() { return location; }
    public void setLocation(Location location) { this.location = location; }

    public Date getDate() { return date; }
    public void setDate(Date date) { this.date = date; }

    public Double getCelsius() { return celsius; }
    public void setCelsius(Double celsius) { this.celsius = celsius; }
}