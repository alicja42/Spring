package com.example.lab10.model;
import java.time.LocalDate;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Meteo{

    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
    private LocalDate date;
    private double temperature;
    @ManyToOne
    @JoinColumn(name="locationId")
    private Location location;

    public Meteo(){}

    public Meteo(LocalDate date, double temperature, Location location){
        this.date=date;
        this.temperature=temperature;
        this.location=location;
    }

    public Long getId(){
        return id;
    }

    public LocalDate getDate(){
        return date;
    }

    public double getTemperature(){
        return temperature;
    }

    public Location getLocation(){
        return location;
    }

    public void setId(Long id){
        this.id=id;
    }

    public void setDate(LocalDate date){
        this.date=date;
    }

    public void setTemperature(double temperature){
        this.temperature=temperature;
    }

    public void setLocation(Location location){
        this.location=location;
    }
}
