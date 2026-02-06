package writerslog.writer_tracker.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

import writerslog.writer_tracker.model.Chapter;

@Repository
public interface ChapterRepository extends JpaRepository<Chapter, Long> {

    List<Chapter> findByProjectIdAndUserId(Long projectId, Long userId);

    Optional<Chapter> findByIdAndUserId(Long id, Long userId);
}