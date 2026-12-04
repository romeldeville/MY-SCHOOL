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
    @AttributeOverride(name = "id", column = @Column(name = "ID_INFORMATIONS_PERSONNEL"))
})
public class InformationsPersonnel extends AbstractEntity {
    @Column(name = "MATRICULE")
    private String matricule;
    @Column(name = "DIPLOME_PROFESSIONNEL")
    private String diplomeProfessionnel;
    @Column(name = "DISCIPLINE_DE_FORMATION")
    private String disciplineDeFormation;
    @Column(name = "GRADE")
    private String grade;
    @Column(name = "POSTE_OCCUPE")
    private String posteOccupe;
    @Column(name = "STATUT")
    private String statut;
    @Column(name = "DATE_ARRIVEE")
    private LocalDate dateArrivee;
    @Column(name = "REFERENCE_ACTE_RECRUTEMENT")
    private String referenceActeRecrutement;
    @Column(name = "REGION_ORIGINE")
    private String regionOrigine;
    @Column(name = "DEPARTEMENT_ORIGINE")
    private String departementOrigine;
    @Column(name = "ARRONDISSEMENT_ORIGINE")
    private String arrondissementOrigine;
    @Column(name = "SISTUATION_MATRIMONIALE")
    private String sistuationMatrimoniale;
    @Column(name = "NOM_CONJOINT")
    private String nomConjoint;
    @Column(name = "PROFESSION_CONJOINT")
    private String professionConjoint;
    @Column(name = "DIPLOME_ACADEMIQUE")
    private String diplomeAcademique;
    @Column(name = "QUOTA_HORAIRE")
    private Double quotaHoraire;
    @Column(name = "DATE_ENTREE_FONCTION_PUBLIQUE")
    private LocalDate dateEntreeFonctionPublique;
    @Column(name = "INDICE_SOLDE")
    private Integer indiceSolde;
    @Column(name = "INDICE_CARRIERE")
    private Integer indiceCarriere;
    @Column(name = "ECHELON")
    private Integer echelon;
    @Column(name = "CATEGORIE")
    private String categorie;
    @Column(name = "CORPS")
    private String corps;
    @Column(name = "DATE_PROMOTION")
    private LocalDate datePromotion;
    @Column(name = "REFERENCE_TEXTE_NOMINATION")
    private String referenceTexteNomination;
    @Column(name = "VENANT_DE")
    private String venantDe;
    @Column(name = "RANG_DU_POSTE")
    private String rangDuPoste;
    @Column(name = "SITUATION_INDEMNITAIRE")
    private String situationIndemnitaire;
    @Column(name = "DATE_DERNIER_AVANCEMENT")
    private LocalDate dateDernierAvancement;
    @Column(name = "POSITION_ACTUELLE")
    private String positionActuelle;

    @ManyToOne
    @JoinColumn(name = "ID_PERSONNEL")
    private Personnel personnel;
    @ManyToOne
    @JoinColumn(name = "ID_INFORMATIONS_ETABLISSEMENT_SCOLAIRE")
    private InformationsEtablissementScolaire informationsEtablissementScolaire;

    @OneToMany(mappedBy = "informationsPersonnel")
    private List<AbsencePersonnel> absencePersonnelList;

    @OneToMany(mappedBy = "informationsPersonnel")
    private List<CoursEnseignant> coursEnseignantList;
}
