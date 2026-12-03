package rms.myschool.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@NoArgsConstructor
@Getter
@Setter
@Entity
public class AnneeScolaire extends AbstractEntity {
    private String nom;
    private String description;
    private String nomAnglais;
    private String descriptionAnglais;
    private Boolean enCours;

    @OneToMany(mappedBy = "anneeScolaire")
    private List<InformationsEtablissementScolaire> informationsEtablissementScolaireList;
}
