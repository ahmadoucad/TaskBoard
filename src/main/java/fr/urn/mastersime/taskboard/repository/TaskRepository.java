package fr.urn.mastersime.taskboard.repository;

import fr.urn.mastersime.taskboard.model.Task;
import fr.urn.mastersime.taskboard.model.Task.Status;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.faces.context.FacesContext;
import jakarta.servlet.ServletContext;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

// Gestion de la collection des tâches, partagée par tous les utilisateurs
@ApplicationScoped
public class TaskRepository {

    private static final String DATA_FILE = "/WEB-INF/tasks.txt";

    private final Map<Integer, Task> tasks = new TreeMap<>();
    private int nextId = 1;

    // Au démarrage : chargement du fichier texte placé dans WEB-INF
    @PostConstruct
    public void init() {
        ServletContext servletContext = (ServletContext) FacesContext.getCurrentInstance()
                .getExternalContext().getContext();
        String realPath = servletContext.getRealPath(DATA_FILE);
        if (realPath == null) {
            return;
        }
        try {
            for (String line : Files.readAllLines(Path.of(realPath), StandardCharsets.UTF_8)) {
                Task task = parse(line);
                if (task != null) {
                    tasks.put(task.getId(), task);
                    nextId = Math.max(nextId, task.getId() + 1);
                }
            }
        } catch (IOException e) {
            System.err.println("Unable to read " + DATA_FILE + ": " + e.getMessage());
        }
    }

    // Lecture d'une ligne "id,nom,description,STATUT" (null si ligne invalide)
    private Task parse(String line) {
        int first = line.indexOf(',');
        int second = line.indexOf(',', first + 1);
        int last = line.lastIndexOf(',');
        if (first < 0 || second < 0 || last <= second) {
            return null;
        }
        try {
            int id = Integer.parseInt(line.substring(0, first).trim());
            String name = line.substring(first + 1, second).trim();
            String description = line.substring(second + 1, last).trim();
            Status status = Status.valueOf(line.substring(last + 1).trim());
            return new Task(id, name, description, status);
        } catch (IllegalArgumentException e) {
            return null;
        }
    }

    // Ajout : le repository attribue l'identifiant
    public synchronized Task add(String name, String description, Status status) {
        Task task = new Task(nextId++, name, description, status);
        tasks.put(task.getId(), task);
        return task;
    }

    // Recherche par identifiant (null si absente)
    public synchronized Task findById(int id) {
        return tasks.get(id);
    }

    // Recherche par statut
    public synchronized List<Task> findByStatus(Status status) {
        List<Task> result = new ArrayList<>();
        for (Task task : tasks.values()) {
            if (task.getStatus() == status) {
                result.add(task);
            }
        }
        return result;
    }

    // Modification (false si la tâche n'existe plus)
    public synchronized boolean update(int id, String name, String description, Status status) {
        Task task = tasks.get(id);
        if (task == null) {
            return false;
        }
        task.setName(name);
        task.setDescription(description);
        task.setStatus(status);
        return true;
    }

    // Suppression (false si la tâche n'existe plus)
    public synchronized boolean delete(int id) {
        return tasks.remove(id) != null;
    }
}
