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
    @AttributeOverride(name = "id", column = @Column(name = "ID_COMPETENCE"))
})
public class Competence extends AbstractEntity {
    @Column(name = "COMPETENCE_PREMIERE_EVALUATION")
    private String competencePremiereEvaluation;
    @Column(name = "COMPETENCE_DEUXIEME_EVALUATION")
    private String competenceDeuxiemeEvaluation;
    @Column(name = "COMPETENCE_TROISIEME_EVALUATION")
    private String competenceTroisiemeEvaluation;
    @Column(name = "COMPETENCE_QUATRIEME_EVALUATION")
    private String competenceQuatriemeEvaluation;
    @Column(name = "COMPETENCE_CINQUIEME_EVALUATION")
    private String competenceCinquiemeEvaluation;
    @Column(name = "COMPETENCE_SIXIEME_EVALUATION")
    private String competenceSixiemeEvaluation;
    @Column(name = "COMPETENCE_SEPTIEME_EVALUATION")
    private String competenceSeptiemeEvaluation;
    @Column(name = "COMPETENCE_HUITIEME_EVALUATION")
    private String competenceHuitiemeEvaluation;
    @Column(name = "COMPETENCE_NEUVIEME_EVALUATION")
    private String competenceNeuviemeEvaluation;

    @ManyToOne
    @JoinColumn(name = "ID_COUR_NIVEAU")
    private CourNiveau courNiveau;
}
