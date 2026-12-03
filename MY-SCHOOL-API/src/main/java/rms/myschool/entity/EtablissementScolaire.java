package rms.myschool.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.List;

@NoArgsConstructor
@Getter
@Setter
@Entity
public class EtablissementScolaire extends AbstractEntity {
    private String immatriculation;
    private LocalDate dateCreation;
    private LocalDate dateOuverture;
    private String nomFondateur;
    private String contactFondateur;

    @OneToMany(mappedBy = "etablissementScolaire")
    private List<InformationsEtablissementScolaire> informationsEtablissementScolaireList;
}
