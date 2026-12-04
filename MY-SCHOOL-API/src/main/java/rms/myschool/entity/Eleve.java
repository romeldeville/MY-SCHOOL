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

import java.time.LocalDate;
import java.util.List;

@NoArgsConstructor
@Getter
@Setter
@Entity
@AttributeOverrides({
    @AttributeOverride(name = "id", column = @Column(name = "ID_ELEVE"))
})
public class Eleve extends AbstractEntity {
    @Column(name = "NOM")
    private String nom;
    @Column(name = "PRENOM")
    private String prenom;
    @Column(name = "DATE_NAISSANCE")
    private LocalDate dateNaissance;
    @Column(name = "LIEU_NAISSANCE")
    private String lieuNaissance;
    @Column(name = "SEXE")
    private String sexe;
    @Column(name = "NOM_PERE")
    private String nomPere;
    @Column(name = "NOM_MERE")
    private String nomMere;
    @Column(name = "NOM_TUTEUR")
    private String nomTuteur;
    @Column(name = "CONTACTS_PARENTS")
    private String contactsParents;

    @ManyToOne
    @JoinColumn(name = "ID_COMPTE_UTILISATEUR")
    private CompteUtilisateur compteUtilisateur;

    @OneToMany(mappedBy = "eleve")
    private List<Inscription> inscriptionList;
}
