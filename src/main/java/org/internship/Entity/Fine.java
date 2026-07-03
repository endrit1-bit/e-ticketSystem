package org.internship.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@NamedQuery(name = "Fine.findAll",
query = "SELECT f FROM Fine f")
@NamedQuery(
        name = "Fine.findByCitizen",
        query = "SELECT f FROM Fine f WHERE f.vehicle.citizen.id = :citizenId")
@NamedQuery(
        name = "Fine.findByPlateNumber",
        query = "SELECT f FROM Fine f WHERE f.vehicle.plateNumber = :plateNumber"
)

public class Fine {


    public enum FineStatus {
        UNPAID,
        PAID,
        CANCELLED
    }
    @Enumerated(EnumType.STRING)
    private FineStatus status = FineStatus.UNPAID;



    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(nullable = false, length = 100)
    private String fineReason;

    @ManyToOne
    @JoinColumn(name = "police_id", nullable = false)
    private Police police;

    @ManyToOne
    @JoinColumn(name = "vehicle_id",nullable = false)
    private Vehicle vehicle;




}
