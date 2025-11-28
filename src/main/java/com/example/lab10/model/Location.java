package com.example.lab10.model;
import java.util.ArrayList;
import java.util.List;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class Location{
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
    private String city;
    private String country;

    @OneToMany(mappedBy="location", cascade=CascadeType.ALL, orphanRemoval=true)
    private List<Meteo> meteoData = new ArrayList<>();

    public Location(){}

    public Location(String city, String country){
        this.city=city;
        this.country=country;
    }

    public Long getId(){
        return id;
    }

    public String getCity(){
        return city;
    }

    public String getCountry(){
        return country;
    }

    public List<Meteo> getMeteoData(){
        return meteoData;
    }

    public void setId(Long id){
        this.id=id;
    }

    public void setCity(String city){
        this.city=city;
    }

    public void setCountry(String country){
        this.country=country;
    }

    public void setMeteoData(List<Meteo> meteoData){
        this.meteoData=meteoData;
    }

    public void addMeteo(Meteo meteo){
        meteoData.add(meteo);
        meteo.setLocation(this);
    }

    public void removeMeteo(Meteo meteo){
        meteoData.remove(meteo);
        meteo.setLocation(null);
    }
}