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
    @AttributeOverride(name = "id", column = @Column(name = "ID_COMPTE_UTILISATEUR"))
})
public class CompteUtilisateur extends AbstractEntity {
    @Column(name = "LOGIN")
    private String login;
    @Column(name = "MOT_PASSE")
    private String motPasse;

    @ManyToOne
    @JoinColumn(name = "ID_ROLE")
    private Role role;

    @OneToMany(mappedBy = "compteUtilisateur")
    private List<Personnel> personnelList;

    @OneToMany(mappedBy = "compteUtilisateur")
    private List<Eleve> eleveList;
}
