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
    @AttributeOverride(name = "id", column = @Column(name = "ID_PERSONNEL"))
})
public class Personnel extends AbstractEntity {
    @Column(name = "NOM")
    private String nom;
    @Column(name = "PRENOM")
    private String prenom;
    @Column(name = "SEXE")
    private String sexe;
    @Column(name = "CONTACTS")
    private String contacts;
    @Column(name = "DATE_NAISSANCE")
    private LocalDate dateNaissance;
    @Column(name = "LIEU_NAISSANCE")
    private String lieuNaissance;
    @Column(name = "ETHNIE")
    private String ethnie;
    @Column(name = "NOM_PERE")
    private String nomPere;
    @Column(name = "NOM_MERE")
    private String nomMere;

    @ManyToOne
    @JoinColumn(name = "ID_COMPTE_UTILISATEUR")
    private CompteUtilisateur compteUtilisateur;

    @OneToMany(mappedBy = "personnel")
    private List<InformationsPersonnel> informationsPersonnelList;
}
