package pl.zut.edu.kj46554.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.format.annotation.DateTimeFormat;
import pl.zut.edu.kj46554.entity.Location;
import pl.zut.edu.kj46554.entity.Meteo;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import java.util.Date;

@RepositoryRestResource
public interface MeteoRepository extends JpaRepository<Meteo, Long> {

    Page<Meteo> findByDateGreaterThanEqualAndLocation(@DateTimeFormat(pattern = "yyyy-MM-dd") Date date, Location location, Pageable pageable);
}