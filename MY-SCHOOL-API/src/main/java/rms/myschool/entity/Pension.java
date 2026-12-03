package rms.myschool.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@NoArgsConstructor
@Getter
@Setter
@Entity
public class Pension extends AbstractEntity {
    private String description;

    @OneToMany(mappedBy = "pension")
    private List<Frais> fraisList;
}
