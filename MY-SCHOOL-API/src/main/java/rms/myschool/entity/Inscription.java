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
    @AttributeOverride(name = "id", column = @Column(name = "ID_INSCRIPTION"))
})
public class Inscription extends AbstractEntity {
    @Column(name = "REDOUBLANT")
    private Boolean redoublant;
    @Column(name = "PHOTO")
    private String photo;

    @ManyToOne
    @JoinColumn(name = "ID_ELEVE")
    private Eleve eleve;

    @ManyToOne
    @JoinColumn(name = "ID_CLASSE")
    private Classe classe;

    @OneToMany(mappedBy = "inscription")
    private List<Note> noteList;

    @OneToMany(mappedBy = "inscription")
    private List<Discipline> disciplineList;

    @OneToMany(mappedBy = "inscription")
    private List<Paiement> paiementList;

    @OneToMany(mappedBy = "inscription")
    private List<AbsenceEleve> absenceEleveList;
}
