# TaskBoard

Cheikh Ahmadou DIOP, Master 2 SD, parcours SIME, Université de Rouen Normandie.

## Architecture

Application Jakarta EE en Jakarta Faces avec CDI.

- model : Task, une tâche avec un nom, une description et un statut
- repository : TaskRepository, qui gère la liste des tâches chargée depuis tasks.txt
- bean : TaskListBean (accueil), NewTaskBean (création) et DetailTaskBean (détail, modification, suppression)
- vues : tasks.xhtml, form.xhtml et details.xhtml, avec un en-tête et un pied de page communs

Le WAR se trouve dans target/taskboard.war
