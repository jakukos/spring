package pl.zut.edu.kj46554.entity;

import jakarta.persistence.*;
import java.util.List;

@Entity
public class Location {

    @Id
    @GeneratedValue
    private Long id;

    private String city;
    private String country;
    private Double latitude;
    private Double longitude;

    @OneToMany(mappedBy = "location")
    private List<Meteo> meteos;

    public Long getId() { return id; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public String getCountry() { return country; }
    public void setCountry(String country) { this.country = country; }

    public Double getLatitude() { return latitude; }
    public void setLatitude(Double latitude) { this.latitude = latitude; }

    public Double getLongitude() { return longitude; }
    public void setLongitude(Double longitude) { this.longitude = longitude; }

    public List<Meteo> getMeteos() { return meteos; }
    public void setMeteos(List<Meteo> meteos) { this.meteos = meteos; }
}