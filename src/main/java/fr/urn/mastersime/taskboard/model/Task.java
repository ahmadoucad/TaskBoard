package fr.urn.mastersime.taskboard.model;

import java.io.Serializable;

// Une tâche : identifiant, nom, description et statut
public class Task implements Serializable {

    // Les trois statuts possibles, avec un libellé pour l'affichage
    public enum Status {
        TODO("To do"),
        DOING("In progress"),
        DONE("Done");

        private final String label;

        Status(String label) {
            this.label = label;
        }

        public String getLabel() {
            return label;
        }
    }

    private int id;
    private String name;
    private String description;
    private Status status;

    // Constructeur par défaut (JavaBean)
    public Task() {
    }

    public Task(int id, String name, String description, Status status) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.status = status;
    }

    // Getters / setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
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
