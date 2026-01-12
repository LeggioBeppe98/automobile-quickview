package com.autoview.backend.repository;

import com.autoview.backend.model.Car;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CarRepository extends JpaRepository<Car, Long> {
    // Spring Data JPA creerà automaticamente l'implementazione

    // Metodi di ricerca base
    List<Car> findByManufacturer(String manufacturer);
    List<Car> findByVehicleType(String vehicleType);
    List<Car> findByManufacturerContainingIgnoreCase(String manufacturer);

    // Ricerca per range di prezzo
    List<Car> findByPriceInThousandsBetween(Double minPrice, Double maxPrice);

    // Ricerca per potenza minima
    List<Car> findByHorsepowerGreaterThanEqual(Integer minHorsepower);

    // Query personalizzata per ricerca avanzata
    @Query("SELECT c FROM Car c WHERE " +
            "(:manufacturer IS NULL OR LOWER(c.manufacturer) LIKE LOWER(CONCAT('%', :manufacturer, '%'))) AND " +
            "(:vehicleType IS NULL OR c.vehicleType = :vehicleType) AND " +
            "(:minPrice IS NULL OR c.priceInThousands >= :minPrice) AND " +
            "(:maxPrice IS NULL OR c.priceInThousands <= :maxPrice) AND " +
            "(:minHorsepower IS NULL OR c.horsepower >= :minHorsepower)")
    List<Car> searchCars(
            @Param("manufacturer") String manufacturer,
            @Param("vehicleType") String vehicleType,
            @Param("minPrice") Double minPrice,
            @Param("maxPrice") Double maxPrice,
            @Param("minHorsepower") Integer minHorsepower
    );
}
