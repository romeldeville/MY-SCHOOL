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
    @AttributeOverride(name = "id", column = @Column(name = "ID_ROLE"))
})
public class Role extends AbstractEntity {
    @Column(name = "NOM")
    private String nom;
    @Column(name = "NOM_ANGLAIS")
    private String nomAnglais;
    @Column(name = "DESCRIPTION")
    private String description;
    @Column(name = "DESCRIPTION_ANGLAIS")
    private String descriptionAnglais;

    @OneToMany(mappedBy = "role")
    private List<CompteUtilisateur> compteUtilisateurList;
}
