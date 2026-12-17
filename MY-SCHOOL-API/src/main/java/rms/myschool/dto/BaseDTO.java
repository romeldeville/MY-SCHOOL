package rms.myschool.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@NoArgsConstructor
@Getter
@Setter
public abstract class AbstractDTO {
    private Long id;
    private LocalDateTime dateEnregistrement;
    private LocalDateTime dateModification;
    private Long responsableEnregistrement;
    private Long responsableModification;
}
