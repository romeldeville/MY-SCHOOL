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
    @AttributeOverride(name = "id", column = @Column(name = "ID_COURS_ENSEIGNANT"))
})
public class CoursEnseignant extends AbstractEntity {
    @ManyToOne
    @JoinColumn(name = "ID_COUR_NIVEAU")
    private CourNiveau courNiveau;

    @ManyToOne
    @JoinColumn(name = "ID_CLASSE")
    private Classe classe;

    @ManyToOne
    @JoinColumn(name = "ID_INFORMATIONS_PERSONNEL")
    private InformationsPersonnel informationsPersonnel;

    @OneToMany(mappedBy = "coursEnseignant")
    private List<Note> noteList;

    @OneToMany(mappedBy = "coursEnseignant")
    private List<LigneEmploiDuTemps> ligneEmploiDuTempsList;
}
