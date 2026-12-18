package fr.urn.mastersime.taskboard.bean;

import fr.urn.mastersime.taskboard.model.Task;
import fr.urn.mastersime.taskboard.model.Task.Status;
import fr.urn.mastersime.taskboard.repository.TaskRepository;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import java.util.List;

// Backing bean de tasks.xhtml : les trois listes de la page d'accueil
@Named("taskList")
@RequestScoped
public class TaskListBean {

    @Inject
    private TaskRepository repository;

    public List<Task> getTodoTasks() {
        return repository.findByStatus(Status.TODO);
    }

    public List<Task> getDoingTasks() {
        return repository.findByStatus(Status.DOING);
    }

    public List<Task> getDoneTasks() {
        return repository.findByStatus(Status.DONE);
    }
}
