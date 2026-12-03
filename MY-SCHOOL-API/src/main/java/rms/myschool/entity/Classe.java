package rms.myschool.entity;

import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@Getter
@Setter
@Entity
public class Classe extends AbstractEntity {
    private String nom;
    private String abreviation;
}
