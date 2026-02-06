package writerslog.writer_tracker.service;

import org.springframework.stereotype.Service;
import java.util.List;

import writerslog.writer_tracker.model.Chapter;
import writerslog.writer_tracker.repository.ChapterRepository;

@Service
public class ChapterService {

    private final ChapterRepository chapterRepository;

    public ChapterService(ChapterRepository chapterRepository) {
        this.chapterRepository = chapterRepository;
    }

    public Chapter createChapter(String title, Integer wordCount, Long projectId, Long userId) {
        Chapter chapter = new Chapter(title, wordCount, projectId, userId);
        return chapterRepository.save(chapter);
    }

    public List<Chapter> getChapters(Long projectId, Long userId) {
        return chapterRepository.findByProjectIdAndUserId(projectId, userId);
    }
}