package rms.myschool.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.AttributeOverride;
import jakarta.persistence.AttributeOverrides;
import jakarta.persistence.Column;
import jakarta.persistence.JoinColumn;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@Getter
@Setter
@Entity
@AttributeOverrides({
    @AttributeOverride(name = "id", column = @Column(name = "ID_LIGNE_EMPLOI_DU_TEMPS"))
})
public class LigneEmploiDuTemps extends AbstractEntity {
    @ManyToOne
    @JoinColumn(name = "ID_JOUR_SEMAINE")
    private JourSemaine jourSemaine;

    @ManyToOne
    @JoinColumn(name = "ID_CRENEAU_HORAIRE")
    private CreneauHoraire creneauHoraire;

    @ManyToOne
    @JoinColumn(name = "ID_COURS_ENSEIGNANT")
    private CoursEnseignant coursEnseignant;
}
