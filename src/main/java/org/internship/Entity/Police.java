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
@NamedQuery(name = "Police.findAll",
query = "SELECT p FROM Police p")
@ToString(exclude = "fines")

public class Police extends User {

    @Column(nullable = false,length = 100)
    private String badgeNumber;

    @OneToMany(mappedBy = "police")
    List<Fine> fines = new ArrayList<>();




}
