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
@NamedQuery(
        name = "Vehicle.findAll",
        query = "SELECT v FROM Vehicle v"
)

@NamedQuery(
        name = "Vehicle.findByPlateNumber",
        query = "SELECT v FROM Vehicle v WHERE v.plateNumber = :plateNumber"
)
@ToString(exclude = "fines")
public class Vehicle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(nullable = false,length = 100)
    private String plateNumber;

    @ManyToOne
    @JoinColumn(name = "citizen_id", nullable = false)
    private Citizen citizen;

    @OneToMany(mappedBy = "vehicle")
    List<Fine> fines = new ArrayList<>();

}

