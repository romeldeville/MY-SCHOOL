package rms.myschool.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import jakarta.persistence.AttributeOverride;
import jakarta.persistence.AttributeOverrides;
import jakarta.persistence.Column;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@NoArgsConstructor
@Getter
@Setter
@Entity
@AttributeOverrides({
    @AttributeOverride(name = "id", column = @Column(name = "ID_PENSION"))
})
public class Pension extends AbstractEntity {
    @Column(name = "DESCRIPTION")
    private String description;

    @OneToMany(mappedBy = "pension")
    private List<Niveau> niveauList;

    @OneToMany(mappedBy = "pension")
    private List<Frais> fraisList;
}
