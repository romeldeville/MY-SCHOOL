package rms.myschool.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import rms.myschool.entity.Note;

public interface NoteRepository extends JpaRepository<Note, Long> {
}
