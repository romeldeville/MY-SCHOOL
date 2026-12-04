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
    @AttributeOverride(name = "id", column = @Column(name = "ID_NOTE"))
})
public class Note extends AbstractEntity {
    @Column(name = "PREMIERE_EVALUATION")
    private Double premiereEvaluation;
    @Column(name = "DEUXIEME_EVALUATION")
    private Double deuxiemeEvaluation;
    @Column(name = "TROISIEME_EVALUATION")
    private Double troisiemeEvaluation;
    @Column(name = "QUATRIEME_EVALUATION")
    private Double quatriemeEvaluation;
    @Column(name = "CINQUIEME_EVALUATION")
    private Double cinquiemeEvaluation;
    @Column(name = "SIXIEME_EVALUATION")
    private Double sixiemeEvaluation;
    @Column(name = "SEPTIEME_EVALUATION")
    private Double septiemeEvaluation;
    @Column(name = "HUITIEME_EVALUATION")
    private Double huitiemeEvaluation;
    @Column(name = "NEUVIEME_EVALUATION")
    private Double neuviemeEvaluation;

    @ManyToOne
    @JoinColumn(name = "ID_INSCRIPTION")
    private Inscription inscription;

    @ManyToOne
    @JoinColumn(name = "ID_COURS_ENSEIGNANT")
    private CoursEnseignant coursEnseignant;
}
