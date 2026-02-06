package writerslog.writer_tracker.controller;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import writerslog.writer_tracker.model.Chapter;
import writerslog.writer_tracker.model.User;
import writerslog.writer_tracker.service.ChapterService;
import writerslog.writer_tracker.service.UserService;

@RestController
@RequestMapping("/chapters")
public class ChapterController {

    private final ChapterService chapterService;
    private final UserService userService;

    public ChapterController(ChapterService chapterService,
                             UserService userService) {
        this.chapterService = chapterService;
        this.userService = userService;
    }

    @PostMapping
    public Chapter createChapter(@RequestParam String title,
                                 @RequestParam Integer wordCount,
                                 @RequestParam Long projectId) {

        String username = SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();

        User user = userService.getByUsername(username);

        return chapterService.createChapter(
                title,
                wordCount,
                projectId,
                user.getId()
        );
    }

    @GetMapping
    public List<Chapter> listChapters(@RequestParam Long projectId) {

        String username = SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();

        User user = userService.getByUsername(username);

        return chapterService.getChapters(projectId, user.getId());
    }
}