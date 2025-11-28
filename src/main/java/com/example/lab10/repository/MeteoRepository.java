package com.example.lab10.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDate;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import com.example.lab10.model.Location;
import com.example.lab10.model.Meteo;

@RepositoryRestResource
public interface MeteoRepository extends JpaRepository<Meteo, Long>{
    Page<Meteo> findByDateGreaterThanEqualAndLocation(@DateTimeFormat(iso=DateTimeFormat.ISO.DATE) LocalDate date,
    Location location,
    Pageable pageable);
}