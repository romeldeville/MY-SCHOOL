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
public class Niveau extends AbstractEntity {
    private String nom;
    private Integer ageMinimalAdmis;
    private Integer ageMaximalAdmis;
    private Double moyenneAdmise;
    private Double moyennePassage;

    @ManyToOne
    private Pension pension;
}
