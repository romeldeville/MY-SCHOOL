package rms.myschool.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import jakarta.persistence.AttributeOverride;
import jakarta.persistence.AttributeOverrides;
import jakarta.persistence.Column;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@NoArgsConstructor
@Getter
@Setter
@Entity
@AttributeOverrides({
    @AttributeOverride(name = "id", column = @Column(name = "ID_ANNEE_SCOLAIRE"))
})
public class AnneeScolaire extends AbstractEntity {
    @Column(name = "NOM")
    private String nom;
    @Column(name = "DESCRIPTION")
    private String description;
    @Column(name = "NOM_ANGLAIS")
    private String nomAnglais;
    @Column(name = "DESCRIPTION_ANGLAIS")
    private String descriptionAnglais;
    @Column(name = "EN_COURS")
    private Boolean enCours;

    @OneToMany(mappedBy = "anneeScolaire")
    private List<InformationsEtablissementScolaire> informationsEtablissementScolaireList;
    @OneToMany(mappedBy = "anneeScolaire")
    private List<Periode> periodeList;
}
