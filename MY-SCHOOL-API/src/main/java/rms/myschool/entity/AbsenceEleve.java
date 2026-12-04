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
import java.time.LocalTime;

@NoArgsConstructor
@Getter
@Setter
@Entity
@AttributeOverrides({
    @AttributeOverride(name = "id", column = @Column(name = "ID_ABSENCE_ELEVE"))
})
public class AbsenceEleve extends AbstractEntity {
    @Column(name = "DATE_APPEL")
    private LocalDate dateAppel;
    @Column(name = "HEURE_DEBUT")
    private LocalTime heureDebut;
    @Column(name = "HEURE_FIN")
    private LocalTime heureFin;
    @Column(name = "COMMENTAIRE")
    private String commentaire;
    @Column(name = "JUSTIFICATIF")
    private String justificatif;
    @Column(name = "DOCUMENT_PATH")
    private String documentPath;
    @Column(name = "VALIDE")
    private Boolean valide;
    @Column(name = "DATE_VALIDATION")
    private LocalDate dateValidation;
    @Column(name = "VALIDE_PAR")
    private Long validePar;

    @ManyToOne
    @JoinColumn(name = "ID_INSCRIPTION")
    private Inscription inscription;
}
