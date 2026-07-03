package org.internship.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@NamedQuery(name = "Citizen.findAll",
query = "SELECT c FROM Citizen c")
@ToString(exclude = "vehicles")

public class Citizen extends User {

    @Column(nullable = false,length = 100)
    private String driverLicenseNumber;

    @OneToMany(mappedBy = "citizen")
    List<Vehicle> vehicles = new ArrayList<>();








}
