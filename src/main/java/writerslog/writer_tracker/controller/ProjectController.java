package writerslog.writer_tracker.controller;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

import writerslog.writer_tracker.model.Project;
import writerslog.writer_tracker.model.User;
import writerslog.writer_tracker.service.ProjectService;
import writerslog.writer_tracker.service.UserService;

@RestController
@RequestMapping("/projects")
public class ProjectController {

    private final ProjectService projectService;
    private final UserService userService;

    public ProjectController(ProjectService projectService,
                             UserService userService) {
        this.projectService = projectService;
        this.userService = userService;
    }

    @PostMapping
    public Project createProject(@RequestParam String title) {

        String username = SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();

        User user = userService.getByUsername(username);

        return projectService.createProject(title, user.getId());
    }

    @GetMapping
    public List<Project> listProjects() {

        String username = SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();

        User user = userService.getByUsername(username);

        return projectService.getProjectsForUser(user.getId());
    }
}