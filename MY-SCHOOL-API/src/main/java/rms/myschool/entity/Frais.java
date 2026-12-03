package rms.myschool.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@Getter
@Setter
@Entity
public class Frais extends AbstractEntity {
    private String nom;
    private String description;
    private Double montant;

    @ManyToOne
    private Pension pension;
}
