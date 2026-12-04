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

import java.time.LocalDate;

@NoArgsConstructor
@Getter
@Setter
@Entity
@AttributeOverrides({
    @AttributeOverride(name = "id", column = @Column(name = "ID_PARAMETRE"))
})
public class Parametre extends AbstractEntity {
    @Column(name = "NOMBRE_EVALUATIONS_TRIMESTRIELLES")
    private Integer nombreEvaluationsTrimestrielles;
    @Column(name = "SURFIXE_ENTETE_DOCUMENT")
    private String surfixeEnteteDocument;
    @Column(name = "DATE_RENTREE_SCOLAIRE")
    private LocalDate dateRentreeScolaire;

    @ManyToOne
    @JoinColumn(name = "ID_INFORMATIONS_ETABLISSEMENT_SCOLAIRE")
    private InformationsEtablissementScolaire informationsEtablissementScolaire;
}
