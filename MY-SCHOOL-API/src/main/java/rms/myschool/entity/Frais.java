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

@NoArgsConstructor
@Getter
@Setter
@Entity
@AttributeOverrides({
    @AttributeOverride(name = "id", column = @Column(name = "ID_FRAIS"))
})
public class Frais extends AbstractEntity {
    @Column(name = "NOM")
    private String nom;
    @Column(name = "DESCRIPTION")
    private String description;
    @Column(name = "MONTANT")
    private Double montant;

    @ManyToOne
    @JoinColumn(name = "ID_PENSION")
    private Pension pension;
}
