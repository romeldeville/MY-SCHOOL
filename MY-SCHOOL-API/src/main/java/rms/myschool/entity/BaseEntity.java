package rms.myschool.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@NoArgsConstructor
@Getter
@Setter
@MappedSuperclass
public abstract class AbstractEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID")
    private Long id;
    @Column(name = "DATE_ENREGISTREMENT")
    private LocalDateTime dateEnregistrement;
    @Column(name = "DATE_MODIFICATION")
    private LocalDateTime dateModification;
    @Column(name = "RESPONSABLE_ENREGISTREMENT")
    private Long responsableEnregistrement;
    @Column(name = "RESPONSABLE_MODIFICATION")
    private Long responsableModification;

    @PrePersist
    protected void onCreate() {
        this.dateEnregistrement = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        this.dateModification = LocalDateTime.now();
    }
}
