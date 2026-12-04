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

import java.time.LocalDateTime;

@NoArgsConstructor
@Getter
@Setter
@Entity
@AttributeOverrides({
    @AttributeOverride(name = "id", column = @Column(name = "ID_DEPENSE"))
})
public class Depense extends AbstractEntity {
    @Column(name = "MOTIF")
    private String motif;
    @Column(name = "DATE_DEPENSE")
    private LocalDateTime dateDepense;
    @Column(name = "MONTANT")
    private Double montant;
    @Column(name = "DEVISE")
    private String devise;

    @ManyToOne
    @JoinColumn(name = "ID_INFORMATIONS_ETABLISSEMENT_SCOLAIRE")
    private InformationsEtablissementScolaire informationsEtablissementScolaire;
}
