package com.autoview.backend.model;

import jakarta.persistence.*;

import java.time.LocalDate;

import lombok.*;

@Entity
@Table(name = "cars")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Car {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "manufacturer")
    private String manufacturer;

    @Column(name = "model")
    private String model;

    @Column(name = "sales_in_thousands")
    private Double salesInThousands;

    @Column(name = "__year_resale_value")
    private Double yearResaleValue;

    @Column(name = "vehicle_type")
    private String vehicleType;

    @Column(name = "price_in_thousands")
    private Double priceInThousands;

    @Column(name = "engine_size")
    private Double engineSize;

    @Column(name = "horsepower")
    private Integer horsepower;

    @Column(name = "wheelbase")
    private Double wheelbase;

    @Column(name = "width")
    private Double width;

    @Column(name = "length")
    private Double length;

    @Column(name = "curb_weight")
    private Double curbWeight;

    @Column(name = "fuel_capacity")
    private Double fuelCapacity;

    @Column(name = "fuel_efficiency")
    private Double fuelEfficiency;

    @Column(name = "latest_launch")
    private LocalDate latestLaunch;

    @Column(name = "power_perf_factor")
    private Double powerPerfFactor;
}
