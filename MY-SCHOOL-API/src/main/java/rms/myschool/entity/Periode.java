package rms.myschool.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.AttributeOverride;
import jakarta.persistence.AttributeOverrides;
import jakarta.persistence.Column;
import jakarta.persistence.JoinColumn;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@NoArgsConstructor
@Getter
@Setter
@Entity
@AttributeOverrides({
    @AttributeOverride(name = "id", column = @Column(name = "ID_PERIODE"))
})
public class Periode extends AbstractEntity {
    @Column(name = "NOM")
    private String nom;
    @Column(name = "NOM_ANGLAIS")
    private String nomAnglais;
    @Column(name = "ABREVIATION")
    private String abreviation;
    @Column(name = "ABREVIATION_ANGLAIS")
    private String abreviationAnglais;
    @Column(name = "DEBUT")
    private LocalDate debut;
    @Column(name = "FIN")
    private LocalDate fin;
    @Column(name = "STATUT")
    private Boolean statut;

    @ManyToOne
    @JoinColumn(name = "ID_ANNEE_SCOLAIRE")
    private AnneeScolaire anneeScolaire;
}
