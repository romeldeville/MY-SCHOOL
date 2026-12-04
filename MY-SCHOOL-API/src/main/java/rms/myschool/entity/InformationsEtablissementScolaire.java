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
    @AttributeOverride(name = "id", column = @Column(name = "ID_INFORMATIONS_ETABLISSEMENT_SCOLAIRE"))
})
public class InformationsEtablissementScolaire extends AbstractEntity {
    @Column(name = "PAYS")
    private String pays;
    @Column(name = "PAYS_ANGLAIS")
    private String paysAnglais;
    @Column(name = "DEVISE_PAYS")
    private String devisePays;
    @Column(name = "DEVISE_PAYS_ANGLAIS")
    private String devisePaysAnglais;
    @Column(name = "MINISTERE")
    private String ministere;
    @Column(name = "MINISTERE_ANGLAIS")
    private String ministereAnglais;
    @Column(name = "REGION")
    private String region;
    @Column(name = "REGION_ANGLAIS")
    private String regionAnglais;
    @Column(name = "DEPARTEMENT")
    private String departement;
    @Column(name = "DEPARTEMENT_ANGLAIS")
    private String departementAnglais;
    @Column(name = "ARRONDISSEMENT")
    private String arrondissement;
    @Column(name = "ARRONDISSEMENT_ANGLAIS")
    private String arrondissementAnglais;
    @Column(name = "VILLE")
    private String ville;
    @Column(name = "VILLE_ANGLAIS")
    private String villeAnglais;
    @Column(name = "LOCALISATION")
    private String localisation;
    @Column(name = "LOCALISATION_ANGLAIS")
    private String localisationAnglais;
    @Column(name = "NOM")
    private String nom;
    @Column(name = "NOM_ANGLAIS")
    private String nomAnglais;
    @Column(name = "ABREVIATION")
    private String abreviation;
    @Column(name = "ABREVIATION_ANGLAIS")
    private String abreviationAnglais;
    @Column(name = "DEVISE")
    private String devise;
    @Column(name = "DEVISE_ANGLAIS")
    private String deviseAnglais;
    @Column(name = "TELEPHONE")
    private String telephone;
    @Column(name = "CODE_POSTAL")
    private String codePostal;
    @Column(name = "FAX")
    private String fax;
    @Column(name = "EMAIL")
    private String email;
    @Column(name = "LOGO")
    private String logo;

    @ManyToOne
    @JoinColumn(name = "ID_ANNEE_SCOLAIRE")
    private AnneeScolaire anneeScolaire;
    @ManyToOne
    @JoinColumn(name = "ID_ETABLISSEMENT_SCOLAIRE")
    private EtablissementScolaire etablissementScolaire;

    @OneToMany(mappedBy = "informationsEtablissementScolaire")
    private List<Matiere> matiereList;

    @OneToMany(mappedBy = "informationsEtablissementScolaire")
    private List<Groupe> groupeList;

    @OneToMany(mappedBy = "informationsEtablissementScolaire")
    private List<Cycle> cycleList;

    @OneToMany(mappedBy = "informationsEtablissementScolaire")
    private List<Parametre> parametreList;

    @OneToMany(mappedBy = "informationsEtablissementScolaire")
    private List<JourSemaine> jourSemaineList;

    @OneToMany(mappedBy = "informationsEtablissementScolaire")
    private List<TypeCreneau> typeCreneauList;

    @OneToMany(mappedBy = "informationsEtablissementScolaire")
    private List<Section> sectionList;

    @OneToMany(mappedBy = "informationsEtablissementScolaire")
    private List<InformationsPersonnel> informationsPersonnelList;

    @OneToMany(mappedBy = "informationsEtablissementScolaire")
    private List<Depense> depenseList;

}
