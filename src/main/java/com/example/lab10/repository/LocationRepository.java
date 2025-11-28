package com.example.lab10.repository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import com.example.lab10.model.Location;

@RepositoryRestResource
public interface LocationRepository extends JpaRepository<Location, Long>{
    Page<Location> findByCountry(String country, Pageable pageable);
    Location findByCity(String city);
}