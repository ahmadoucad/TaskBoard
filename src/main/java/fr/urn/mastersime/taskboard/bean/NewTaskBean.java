package fr.urn.mastersime.taskboard.bean;

import fr.urn.mastersime.taskboard.model.Task.Status;
import fr.urn.mastersime.taskboard.repository.TaskRepository;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

// Backing bean de form.xhtml : valeurs saisies et création de la tâche
@Named("newTask")
@RequestScoped
public class NewTaskBean {

    @Inject
    private TaskRepository repository;

    // Contraintes Bean Validation sur les champs du formulaire
    @NotBlank(message = "Name is required")
    @Size(max = 50, message = "Name must not exceed 50 characters")
    private String name;

    @NotBlank(message = "Description is required")
    @Size(max = 500, message = "Description must not exceed 500 characters")
    private String description;

    @NotNull(message = "Status is required")
    private Status status = Status.TODO;

    // Action du bouton "Create" : ajout puis redirection vers l'accueil
    public String create() {
        repository.add(name.trim(), description.trim(), status);
        return "tasks?faces-redirect=true";
    }

    // Statuts proposés dans la liste déroulante
    public Status[] getStatuses() {
        return Status.values();
    }

    // Getters / setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }
}
