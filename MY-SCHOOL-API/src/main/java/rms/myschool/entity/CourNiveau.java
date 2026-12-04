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
    @AttributeOverride(name = "id", column = @Column(name = "ID_COUR_NIVEAU"))
})
public class CourNiveau extends AbstractEntity {
    @Column(name = "COEFFICIENT")
    private Double coefficient;
    @Column(name = "NOMBRE_HEURES_HEBDO")
    private Double nombreHeuresHebdo;

    @ManyToOne
    @JoinColumn(name = "ID_GROUPE")
    private Groupe groupe;

    @ManyToOne
    @JoinColumn(name = "ID_MATIERE")
    private Matiere matiere;

    @ManyToOne
    @JoinColumn(name = "ID_NIVEAU")
    private Niveau niveau;

    @OneToMany(mappedBy = "courNiveau")
    private List<Competence> competenceList;

    @OneToMany(mappedBy = "courNiveau")
    private List<CoursEnseignant> coursEnseignantList;
}
