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
    @AttributeOverride(name = "id", column = @Column(name = "ID_DISCIPLINE"))
})
public class Discipline extends AbstractEntity {
    @Column(name = "RETARDS_TRIMESTRE1")
    private Integer retardsTrimestre1;
    @Column(name = "RETARDS_TRIMESTRE2")
    private Integer retardsTrimestre2;
    @Column(name = "RETARDS_TRIMESTRE3")
    private Integer retardsTrimestre3;
    @Column(name = "ABSENCES_NON_JUSTIFIEES_TRIMESTRE1")
    private Integer absencesNonJustifieesTrimestre1;
    @Column(name = "ABSENCES_NON_JUSTIFIEES_TRIMESTRE2")
    private Integer absencesNonJustifieesTrimestre2;
    @Column(name = "ABSENCES_NON_JUSTIFIEES_TRIMESTRE3")
    private Integer absencesNonJustifieesTrimestre3;
    @Column(name = "ABSENCES_JUSTIFIEES_TRIMESTRE1")
    private Integer absencesJustifieesTrimestre1;
    @Column(name = "ABSENCES_JUSTIFIEES_TRIMESTRE2")
    private Integer absencesJustifieesTrimestre2;
    @Column(name = "ABSENCES_JUSTIFIEES_TRIMESTRE3")
    private Integer absencesJustifieesTrimestre3;
    @Column(name = "BLAMES_TRIMESTRE1")
    private Integer blamesTrimestre1;
    @Column(name = "BLAMES_TRIMESTRE2")
    private Integer blamesTrimestre2;
    @Column(name = "BLAMES_TRIMESTRE3")
    private Integer blamesTrimestre3;
    @Column(name = "EXCLUSIONS_TRIMESTRE1")
    private Integer exclusionsTrimestre1;
    @Column(name = "EXCLUSIONS_TRIMESTRE2")
    private Integer exclusionsTrimestre2;
    @Column(name = "EXCLUSIONS_TRIMESTRE3")
    private Integer exclusionsTrimestre3;
    @Column(name = "AVERTISSEMENTS_TRIMESTRE1")
    private Integer avertissementsTrimestre1;
    @Column(name = "AVERTISSEMENTS_TRIMESTRE2")
    private Integer avertissementsTrimestre2;
    @Column(name = "AVERTISSEMENTS_TRIMESTRE3")
    private Integer avertissementsTrimestre3;
    @Column(name = "RETENUES_TRIMESTRE1")
    private Integer retenuesTrimestre1;
    @Column(name = "RETENUES_TRIMESTRE2")
    private Integer retenuesTrimestre2;
    @Column(name = "RETENUES_TRIMESTRE3")
    private Integer retenuesTrimestre3;

    @ManyToOne
    @JoinColumn(name = "ID_INSCRIPTION")
    private Inscription inscription;
}
