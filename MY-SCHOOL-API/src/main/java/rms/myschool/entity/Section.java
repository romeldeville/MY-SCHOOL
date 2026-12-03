package rms.myschool.entity;

import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@Getter
@Setter
@Entity
public class Section extends AbstractEntity {
    private String nom;
    private String nomAnglais;
    private String description;
    private String descriptionAnglais;
}
