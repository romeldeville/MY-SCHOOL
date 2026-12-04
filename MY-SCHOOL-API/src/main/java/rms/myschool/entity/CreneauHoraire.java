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

import java.time.LocalTime;
import java.util.List;

@NoArgsConstructor
@Getter
@Setter
@Entity
@AttributeOverrides({
    @AttributeOverride(name = "id", column = @Column(name = "ID_CRENEAU_HORAIRE"))
})
public class CreneauHoraire extends AbstractEntity {
    @Column(name = "HEURE_DEBUT")
    private LocalTime heureDebut;
    @Column(name = "HEURE_FIN")
    private LocalTime heureFin;
    @Column(name = "ORDRE")
    private Integer ordre;

    @ManyToOne
    @JoinColumn(name = "ID_TYPE_CRENEAU")
    private TypeCreneau typeCreneau;

    @OneToMany(mappedBy = "creneauHoraire")
    private List<LigneEmploiDuTemps> ligneEmploiDuTempsList;
}
