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
    @AttributeOverride(name = "id", column = @Column(name = "ID_JOUR_SEMAINE"))
})
public class JourSemaine extends AbstractEntity {
    @Column(name = "NOM")
    private String nom;
    @Column(name = "NOM_ANGLAIS")
    private String nomAnglais;
    @Column(name = "ABREVIATION")
    private String abreviation;
    @Column(name = "ABREVIATION_ANGLAIS")
    private String abreviationAnglais;
    @Column(name = "ORDRE")
    private Integer ordre;

    @ManyToOne
    @JoinColumn(name = "ID_INFORMATIONS_ETABLISSEMENT_SCOLAIRE")
    private InformationsEtablissementScolaire informationsEtablissementScolaire;

    @OneToMany(mappedBy = "jourSemaine")
    private List<LigneEmploiDuTemps> ligneEmploiDuTempsList;
}
