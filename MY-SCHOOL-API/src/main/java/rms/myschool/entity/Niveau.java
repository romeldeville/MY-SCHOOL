package rms.myschool.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.AttributeOverride;
import jakarta.persistence.AttributeOverrides;
import jakarta.persistence.Column;
import jakarta.persistence.JoinColumn;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@NoArgsConstructor
@Getter
@Setter
@Entity
@AttributeOverrides({
    @AttributeOverride(name = "id", column = @Column(name = "ID_NIVEAU"))
})
public class Niveau extends AbstractEntity {
    @Column(name = "NOM")
    private String nom;
    @Column(name = "AGE_MINIMAL_ADMIS")
    private Integer ageMinimalAdmis;
    @Column(name = "AGE_MAXIMAL_ADMIS")
    private Integer ageMaximalAdmis;
    @Column(name = "MOYENNE_ADMISE")
    private Double moyenneAdmise;
    @Column(name = "MOYENNE_PASSAGE")
    private Double moyennePassage;

    @ManyToOne
    @JoinColumn(name = "ID_CYCLE")
    private Cycle cycle;

    @ManyToOne
    @JoinColumn(name = "ID_PENSION")
    private Pension pension;

    @OneToMany(mappedBy = "niveau")
    private List<Examen> examenList;

    @OneToMany(mappedBy = "niveau")
    private List<Classe> classeList;

    @OneToMany(mappedBy = "niveau")
    private List<CourNiveau> courNiveauList;
}
