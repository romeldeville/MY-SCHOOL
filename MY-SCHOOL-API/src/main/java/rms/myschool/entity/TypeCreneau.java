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
    @AttributeOverride(name = "id", column = @Column(name = "ID_TYPE_CRENEAU"))
})
public class TypeCreneau extends AbstractEntity {
    @Column(name = "NOM")
    private String nom;
    @Column(name = "NOM_ANGLAIS")
    private String nomAnglais;
    @Column(name = "DUREE_MINUTES")
    private Integer dureeMinutes;

    @ManyToOne
    @JoinColumn(name = "ID_INFORMATIONS_ETABLISSEMENT_SCOLAIRE")
    private InformationsEtablissementScolaire informationsEtablissementScolaire;

    @OneToMany(mappedBy = "typeCreneau")
    private List<CreneauHoraire> creneauHoraireList;
}
