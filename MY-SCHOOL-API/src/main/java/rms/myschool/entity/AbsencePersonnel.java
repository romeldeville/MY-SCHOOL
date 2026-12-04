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
    @AttributeOverride(name = "id", column = @Column(name = "ID_ABSENCE_PERSONNEL"))
})
public class AbsencePersonnel extends AbstractEntity {
    @Column(name = "DATE_ABSENCE")
    private LocalDate dateAbsence;
    @Column(name = "HEURE_DEBUT")
    private LocalTime heureDebut;
    @Column(name = "HEURE_FIN")
    private LocalTime heureFin;
    @Column(name = "MOTIF")
    private String motif;
    @Column(name = "TYPE_ABSENCE")
    private String typeAbsence;
    @Column(name = "COMMENTAIRE")
    private String commentaire;
    @Column(name = "DOCUMENT_PATH")
    private String documentPath;
    @Column(name = "APPROUVE")
    private Boolean approuve;
    @Column(name = "DATE_APPROBATION")
    private LocalDate dateApprobation;
    @Column(name = "APPROUVE_PAR")
    private Long approuvePar;

    @ManyToOne
    @JoinColumn(name = "ID_INFORMATIONS_PERSONNEL")
    private InformationsPersonnel informationsPersonnel;
}
