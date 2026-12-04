package rms.myschool.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import jakarta.persistence.AttributeOverride;
import jakarta.persistence.AttributeOverrides;
import jakarta.persistence.Column;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.List;

@NoArgsConstructor
@Getter
@Setter
@Entity
@AttributeOverrides({
    @AttributeOverride(name = "id", column = @Column(name = "ID_ETABLISSEMENT_SCOLAIRE"))
})
public class EtablissementScolaire extends AbstractEntity {
    @Column(name = "IMMATRICULATION")
    private String immatriculation;
    @Column(name = "DATE_CREATION")
    private LocalDate dateCreation;
    @Column(name = "DATE_OUVERTURE")
    private LocalDate dateOuverture;
    @Column(name = "NOM_FONDATEUR")
    private String nomFondateur;
    @Column(name = "CONTACT_FONDATEUR")
    private String contactFondateur;

    @OneToMany(mappedBy = "etablissementScolaire")
    private List<InformationsEtablissementScolaire> informationsEtablissementScolaireList;
}
