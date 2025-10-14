package com.ecommerce.app.model;


import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "addresses")
public class Address {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "address_id")
    private Long addressId ;
    @NotBlank
    @Size(min=5, message = "le nom de la rue doit avoir au moins 5 lettre ")
    private String street ;


    @NotBlank
    @Size(min=5, message = "le nom du batiment  doit avoir au moins 5 lettre ")
    private String buildingName ;

    @NotBlank
    @Size(min=4, message = "le nom de la ville doit avoir au moins 5 lettre ")
    private String city ;

    @NotBlank
    @Size(min=2, message = "le nom de l'avenue  doit avoir au moins 5 lettre ")
    private String state ;


    @NotBlank
    @Size(min=2, message = "le nom de la rue doit avoir au moins 2 lettre ")
    private String country;


    @NotBlank
    @Size(min=6, message = "le code pin  doit avoir au moins 6 lettre ")
    private String pincode;

    @ToString.Exclude
    @ManyToMany(mappedBy = "adresses")
    private List<User> users ;

    public Address(String street, String buildingName, String state, String city, String country, String pincode) {
        this.street = street;
        this.buildingName = buildingName;
        this.state = state;
        this.city = city;
        this.country = country;
        this.pincode = pincode;
    }
}
