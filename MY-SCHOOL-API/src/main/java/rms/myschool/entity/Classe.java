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
    @AttributeOverride(name = "id", column = @Column(name = "ID_CLASSE"))
})
public class Classe extends AbstractEntity {
    @Column(name = "NOM")
    private String nom;
    @Column(name = "ABREVIATION")
    private String abreviation;

    @ManyToOne
    @JoinColumn(name = "ID_NIVEAU")
    private Niveau niveau;

    @OneToMany(mappedBy = "classe")
    private List<Inscription> inscriptionList;

    @OneToMany(mappedBy = "classe")
    private List<CoursEnseignant> coursEnseignantList;
}
