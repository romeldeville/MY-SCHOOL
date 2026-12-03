package rms.myschool.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@Getter
@Setter
@Entity
public class InformationsEtablissementScolaire extends AbstractEntity {
    private String pays;
    private String paysAnglais;
    private String devisePays;
    private String devisePaysAnglais;
    private String ministere;
    private String ministereAnglais;
    private String region;
    private String regionAnglais;
    private String departement;
    private String departementAnglais;
    private String arrondissement;
    private String arrondissementAnglais;
    private String ville;
    private String villeAnglais;
    private String localisation;
    private String localisationAnglais;
    private String nom;
    private String nomAnglais;
    private String abreviation;
    private String abreviationAnglais;
    private String devise;
    private String deviseAnglais;
    private String telephone;
    private String codePostal;
    private String fax;
    private String email;
    private String logo;

    @ManyToOne
    private AnneeScolaire anneeScolaire;
    @ManyToOne
    private EtablissementScolaire etablissementScolaire;
}
