# inf2050-G12-SPRINT3


## Outils pertinents
Markdown : https://markdown-it.github.io/
Git aide memoire : https://training.github.com/downloads/fr/github-git-cheat-sheet.pdf/  
Intellij Community : https://www.jetbrains.com/idea/download/  


## Test and Deploy

Use the built-in continuous integration in GitLab.

- [ ] [Get started with GitLab CI/CD](https://docs.gitlab.com/ee/ci/quick_start/index.html)
- [ ] [Analyze your code for known vulnerabilities with Static Application Security Testing(SAST)](https://docs.gitlab.com/ee/user/application_security/sast/)
- [ ] [Deploy to Kubernetes, Amazon EC2, or Amazon ECS using Auto Deploy](https://docs.gitlab.com/ee/topics/autodevops/requirements.html)
- [ ] [Use pull-based deployments for improved Kubernetes management](https://docs.gitlab.com/ee/user/clusters/agent/)
- [ ] [Set up protected environments](https://docs.gitlab.com/ee/ci/environments/protected_environments.html)


## Nom du groupe

INF2050-groupe12-sprint2-aut2022.

## Description
Ce logiciel est conçu pour valider les déclarations d'activités de formation continue, effectués durant une période donnée, pour les membres d'un ordre professionnel soit architectes, géologues ou psychologues selon les critères imposées par cet ordre. Dans le cas présent, pour chaque ordre on doit valider des nouvelles exigences comme suit :

- Pour l'ordre d'architectes, ceux sont les mêmes exigences du sprint 1 en plus d'avoir deux cycles de plus à valider et les membres
de l'ordre effectuent 42 heures de formation.

- L'ordre de géologues impose que le cycle soit d'une durée de 3 ans, que le nombre minimum de formation soit de 55 heures
ainsi que le champ "heures_transferees_de_cyle_precedant" ne doit pas exister et d'autre exigences au niveau des 
activitées suivantes: "cours", "projet de recherche" et " groupe de discussion".

- L'ordre de podiatres impose que le cycle soit d'une durée de 3 ans, que le nombre minimum de formation soit de 60 heures
ainsi que le champ "heures_transferees_de_cyle_precedant" ne doit pas exister et d'autre exigences au niveau des 
activitées suivantes: "cours", "projet de recherche" et " groupe de discussion".

- L'ordre de psychologues impose que la période en question, appelée un cycle, soit de 5 ans et que les membres de l'ordre
effectuent un minimum de 90 heures de formation continue durant ce cycle. En plus le champ "heures_transferees_de_cyle_precedant" ne doit pas exister ainsi que d'autre exigences pour les activitees "cours" et "conference" doivent être respectées.

Ainsi, le logiciel validera la formation des membres en annonçant que la formation est complète, pour chaque ordre possede de nouvelle exigences de numero de permis et des nouvelles champs est ajoutés dans le fichier de déclaration (nom, prenom, sexe).

A chaque fois q'on execute un fichier avec des nouvelles données des statistiques seront mise a jours dans le fichier Statistiques.json.


## Installation et usage

Dans ce sprint 3, on a utilisé l'outil de de construction d'application et de gestion de développement, Maven. Donc, on doit suivre les conventions de Maven.

Pour que ce logiciel fonctionne bien il faut : 
1. Ajouter toutes les dépendances nécessaires dans le fichier pom.xml qui est installé à la racine du projet.
2. Installer les fichiers Json que vous voulez traiter dans src/main/resources.
3. Changer la configuration pour mettre deux arguments le nom du fichier d'entrée et le nom du fichier de sortie  et pour rendre le fichier Executable.java l'executable.
4. Installer les fichiers Executable.java, AnalyseurJson.java, AnnalyseursArgs.java, Architecte.java, Geologue.java et Psycologue.java dans src/main/java.
5. Installer les fichiers ArchitecteTest.java, AnalyseurJsonTest.java, GeologueTest.java et PsycologueTest.java dans src/test/java .
6. Compiler et exécuter.

Pour voir les statistiques, il faut enlever les deux argument et les remplacer par soit -S pour afficher les statistiques a la console, ou bien -SR pour réinitialisr les statistiques a 0.

## Support

abdou.nour@courrier.uqam.ca

hamadache.hassina@courrier.uqam.ca

kabbou.fatima_zahra@courrier.uqam.ca


## Auteurs

Fatima zahra kabbou, Nour Abdou, Hamadache Hassina
