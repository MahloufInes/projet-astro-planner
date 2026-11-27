package org.sid.astrobackend.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import java.lang.module.ModuleDescriptor;
import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Lieu {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nom;
    private double latitude;
    private double longitude;

    @OneToMany(mappedBy = "lieu")
    @JsonIgnore
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    @ModuleDescriptor.Builder.Default
    private List<Observation> observations = new ArrayList<>();
}