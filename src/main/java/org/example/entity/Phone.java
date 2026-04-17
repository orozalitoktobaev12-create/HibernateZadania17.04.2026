package org.example.entity;

import jakarta.persistence.*;
import lombok.*;
@Entity
@Table(name = "phones")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
public class Phone {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE,
            generator = "phone_gen")
    @SequenceGenerator(
            name = "phone_gen",
            sequenceName = "phone_seq",
            allocationSize = 1
    )

    private  Long id;
    private  String  model;
    private  String brand;
    private  double price;

    public Phone(String model, String brand, double price) {
        this.model = model;
        this.brand = brand;
        this.price = price;
    }
}
