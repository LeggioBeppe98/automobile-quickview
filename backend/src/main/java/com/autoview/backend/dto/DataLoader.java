package com.autoview.backend.dto;

import com.autoview.backend.model.Car;
import com.autoview.backend.repository.CarRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

@Component
public class DataLoader implements CommandLineRunner {

    @Autowired
    private CarRepository carRepository;

    @Override
    public void run(String... args) throws Exception {
        // Pulisci il database
        carRepository.deleteAll();

        // Carica il file CSV dalla cartella resources
        ClassPathResource resource = new ClassPathResource("car_sales.csv");

        try (BufferedReader br = new BufferedReader(new InputStreamReader(resource.getInputStream()))) {
            String line;
            boolean isFirstLine = true;
            DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("M/d/yyyy");

            while ((line = br.readLine()) != null) {
                if (isFirstLine) {
                    isFirstLine = false; // Salta l'header
                    continue;
                }

                String[] values = line.split(",");
                if (values.length >= 16) {
                    Car car = parseCarFromCSV(values, dateFormatter);
                    if (car != null) {
                        carRepository.save(car);
                    }
                }
            }

            System.out.println("✅ Loaded " + carRepository.count() + " cars from CSV!");
        } catch (Exception e) {
            System.err.println("❌ Error loading CSV: " + e.getMessage());
            // Fallback: carica dati di esempio
            //loadSampleData();
        }
    }

    private Car parseCarFromCSV(String[] values, DateTimeFormatter dateFormatter) {
        try {
            Car car = new Car();
            car.setManufacturer(values[0].trim());
            car.setModel(values[1].trim());
            car.setSalesInThousands(parseDouble(values[2]));
            car.setYearResaleValue(parseDouble(values[3]));
            car.setVehicleType(values[4].trim());
            car.setPriceInThousands(parseDouble(values[5]));
            car.setEngineSize(parseDouble(values[6]));
            car.setHorsepower(parseInteger(values[7]));
            car.setWheelbase(parseDouble(values[8]));
            car.setWidth(parseDouble(values[9]));
            car.setLength(parseDouble(values[10]));
            car.setCurbWeight(parseDouble(values[11]));
            car.setFuelCapacity(parseDouble(values[12]));
            car.setFuelEfficiency(parseDouble(values[13]));
            car.setLatestLaunch(parseDate(values[14], dateFormatter));
            car.setPowerPerfFactor(parseDouble(values[15]));

            return car;
        } catch (Exception e) {
            System.err.println("Error parsing line: " + String.join(",", values));
            return null;
        }
    }

    private Double parseDouble(String value) {
        if (value == null || value.trim().isEmpty()) {
            return null;
        }
        try {
            return Double.parseDouble(value.trim());
        } catch (NumberFormatException e) {
            return null;
        }
    }

    private Integer parseInteger(String value) {
        if (value == null || value.trim().isEmpty()) {
            return null;
        }
        try {
            return Integer.parseInt(value.trim());
        } catch (NumberFormatException e) {
            return null;
        }
    }

    private LocalDate parseDate(String value, DateTimeFormatter formatter) {
        if (value == null || value.trim().isEmpty()) {
            return null;
        }
        try {
            return LocalDate.parse(value.trim(), formatter);
        } catch (Exception e) {
            return null;
        }
    }

    private void loadSampleData() {
        // Dati di esempio se il CSV fallisce
        System.out.println("⚠️ Loading sample data instead...");

        Car car1 = new Car();
        car1.setManufacturer("Toyota");
        car1.setModel("Camry");
        car1.setPriceInThousands(25.0);
        car1.setHorsepower(203);
        car1.setFuelEfficiency(30.0);
        car1.setVehicleType("Passenger");
        car1.setEngineSize(2.5);

        Car car2 = new Car();
        car2.setManufacturer("Honda");
        car2.setModel("Civic");
        car2.setPriceInThousands(22.0);
        car2.setHorsepower(158);
        car2.setFuelEfficiency(32.0);
        car2.setVehicleType("Passenger");
        car2.setEngineSize(1.8);

        carRepository.save(car1);
        carRepository.save(car2);

        System.out.println("✅ Loaded " + carRepository.count() + " sample cars");
    }
}