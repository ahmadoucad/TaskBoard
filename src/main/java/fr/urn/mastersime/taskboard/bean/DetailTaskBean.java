package fr.urn.mastersime.taskboard.bean;

import fr.urn.mastersime.taskboard.model.Task;
import fr.urn.mastersime.taskboard.model.Task.Status;
import fr.urn.mastersime.taskboard.repository.TaskRepository;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.io.Serializable;

// Backing bean de details.xhtml : chargement, modification et suppression d'une tâche
@Named("detailedTask")
@ViewScoped
public class DetailTaskBean implements Serializable {

    @Inject
    private TaskRepository repository;

    // Identifiant reçu dans l'URL (f:viewParam), converti dans onload
    private String id;
    private int taskId;

    // Vrai si la tâche a été trouvée
    private boolean found;

    // Copie des valeurs, modifiées dans le formulaire
    @NotBlank(message = "Name is required")
    @Size(max = 50, message = "Name must not exceed 50 characters")
    private String name;

    @NotBlank(message = "Description is required")
    @Size(max = 500, message = "Description must not exceed 500 characters")
    private String description;

    @NotNull(message = "Status is required")
    private Status status;

    // f:viewAction : charge la tâche avant l'affichage
    public void onload() {
        Task task = null;
        try {
            taskId = Integer.parseInt(id);
            task = repository.findById(taskId);
        } catch (NumberFormatException e) {
            task = null;
        }
        if (task == null) {
            found = false;
            addError("Task " + (id == null ? "" : id + " ") + "not found");
            return;
        }
        found = true;
        name = task.getName();
        description = task.getDescription();
        status = task.getStatus();
    }

    // Action du bouton "Save"
    public String update() {
        if (!repository.update(taskId, name.trim(), description.trim(), status)) {
            addError("Task " + taskId + " no longer exists");
            return null;
        }
        return "tasks?faces-redirect=true";
    }

    // Action du bouton "Delete"
    public String delete() {
        if (!repository.delete(taskId)) {
            addError("Task " + taskId + " no longer exists");
            return null;
        }
        return "tasks?faces-redirect=true";
    }

    // Message global affiché par h:messages
    private void addError(String text) {
        FacesContext.getCurrentInstance()
                .addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, text, null));
    }

    // Statuts proposés dans la liste déroulante
    public Status[] getStatuses() {
        return Status.values();
    }

    // Getters / setters
    public String getId() {
        return id;
    }

    public int getTaskId() {
        return taskId;
    }

    public void setId(String id) {
        this.id = id;
    }

    public boolean isFound() {
        return found;
    }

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
