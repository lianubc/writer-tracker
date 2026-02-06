package writerslog.writer_tracker.service;

import org.springframework.stereotype.Service;

import java.util.List;

import writerslog.writer_tracker.model.Project;
import writerslog.writer_tracker.repository.ProjectRepository;

@Service
public class ProjectService {

    private final ProjectRepository projectRepository;

    public ProjectService(ProjectRepository projectRepository) {
        this.projectRepository = projectRepository;
    }

    public Project createProject(String title, Long userId) {
        Project project = new Project(title, userId);
        return projectRepository.save(project);
    }

    public List<Project> getProjectsForUser(Long userId) {
        return projectRepository.findByUserId(userId);
    }
}