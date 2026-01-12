package com.autoview.backend.service;

import com.autoview.backend.model.Car;
import com.autoview.backend.repository.CarRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class CarService {

    @Autowired
    private CarRepository carRepository;

    // 1. Ottieni tutte le auto
    public List<Car> getAllCars() {
        return carRepository.findAll();
    }

    // 2. Ottieni auto per ID
    public Optional<Car> getCarById(Long id) {
        return carRepository.findById(id);
    }

    // 3. Ricerca avanzata
    public List<Car> searchCars(String manufacturer, String vehicleType,
                                Double minPrice, Double maxPrice,
                                Integer minHorsepower) {
        return carRepository.searchCars(manufacturer, vehicleType,
                minPrice, maxPrice, minHorsepower);
    }

    // 4. Statistiche base
    public Map<String, Object> getBasicStats() {
        List<Car> cars = carRepository.findAll();

        if (cars.isEmpty()) {
            return Collections.singletonMap("message", "No cars available");
        }

        // Calcola statistiche
        DoubleSummaryStatistics priceStats = cars.stream()
                .filter(c -> c.getPriceInThousands() != null)
                .mapToDouble(Car::getPriceInThousands)
                .summaryStatistics();

        DoubleSummaryStatistics horsepowerStats = cars.stream()
                .filter(c -> c.getHorsepower() != null)
                .mapToDouble(Car::getHorsepower)
                .summaryStatistics();

        // Conteggio per marca
        Map<String, Long> manufacturerCount = cars.stream()
                .filter(c -> c.getManufacturer() != null)
                .collect(Collectors.groupingBy(
                        Car::getManufacturer,
                        Collectors.counting()
                ));

        // Conteggio per tipo veicolo
        Map<String, Long> vehicleTypeCount = cars.stream()
                .filter(c -> c.getVehicleType() != null)
                .collect(Collectors.groupingBy(
                        Car::getVehicleType,
                        Collectors.counting()
                ));

        // Risultato
        Map<String, Object> stats = new HashMap<>();
        stats.put("totalCars", cars.size());
        stats.put("priceStats", Map.of(
                "average", priceStats.getAverage(),
                "min", priceStats.getMin(),
                "max", priceStats.getMax()
        ));
        stats.put("horsepowerStats", Map.of(
                "average", horsepowerStats.getAverage(),
                "min", horsepowerStats.getMin(),
                "max", horsepowerStats.getMax()
        ));
        stats.put("manufacturerDistribution", manufacturerCount);
        stats.put("vehicleTypeDistribution", vehicleTypeCount);

        return stats;
    }

    // 5. Ottieni valori distinti per filtri
    public Map<String, List<String>> getFilterOptions() {
        List<Car> cars = carRepository.findAll();

        List<String> manufacturers = cars.stream()
                .map(Car::getManufacturer)
                .filter(Objects::nonNull)
                .distinct()
                .sorted()
                .collect(Collectors.toList());

        List<String> vehicleTypes = cars.stream()
                .map(Car::getVehicleType)
                .filter(Objects::nonNull)
                .distinct()
                .sorted()
                .collect(Collectors.toList());

        return Map.of(
                "manufacturers", manufacturers,
                "vehicleTypes", vehicleTypes
        );
    }
}