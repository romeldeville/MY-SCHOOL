package rms.myschool.entity;

import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@Getter
@Setter
@Entity
public class Examen extends AbstractEntity {
    private String nom;
    private String nomAnglais;
    private String abreviation;
    private String abreviationAnglais;
}
