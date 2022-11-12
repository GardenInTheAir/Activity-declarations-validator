# inf2050-G12-SPRINT2


## Outils pertinents :  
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
Ce logiciel est conçu pour valider les déclarations d'activités de formation continue, effectués durant une période 
donnée, pour les membres d'un ordre professionnel soit architecye, geologue ou psycologue selon les critères imposées
par cet ordre. Dans le cas présent,pour chaque ordre on doit valider des nouvelles exigences comme suit :

L'ordre architecte c'est les memes exigences de sprint1 en plus d'avoir deux cycles de plus a valider et les membre
de l'ordre effectuent 42 heures de formation.

L'ordre geologue impose que le cycle soit d'une duree de 3 ans et que le nombre minimum de formation est de 55 heures
ainsi que le champ "heures_transferees_de_cyle_precedant" ne doit pas exister et d'autre exigences au niveau des 
activitees suivantes:"cours", "projet de recherche" et " groupe de discussion".

L'ordre psycologue impose que la période en question, appelée un cycle, soit de 5 ans et que les membres de l'ordre
effectuent un minimum de 90 heures de formation continue durant ce cycle.
 et en plus le champ "heures_transferees_de_cyle_precedant" ne doit pas exister ainsi que d'autre exigences pour 
les activitees "cours" et "conference"
Ainsi, le logiciel validera la formation des membres en annonçant que la formation est complète.


## Installation et usage
Dans ce sprint2 ,on a utilisee Maven donc on doit suivre les conventions de maven
Pour que ce logiciel fonction bien il faut : 
Ajouter tous les dependances necessaire  dans le pom.xml qui est installé a la racine de projet
Installez le fichier Json que vous voulez traiter dans src/main/resources.

changez la configuration et mettez deux arguments le nom du fichier d'entrer et le nom du fichier de sortie et modifiez
la configuration pour que le fichier Executable.java soit l'executable.

le fichier que vous voulez le traiter  doit être installer à src/main/resources.

Installez les fichiers Executable.java, AnalyseurJson.java, AnalyseurArgs.java, Architecte.java ,Geologue.java
 et Psycologue.java dans src/main/java .
Installez les fichiers ArchitecteTest.java , AnalyseurJsonTest.java, GeologueTest.java et PsycologueTest.java 
 dans src/test/java .

compilez et executez.

## Support

abdou.nour@courrier.uqam.ca

hamadache.hassina@courrier.uqam.ca

kabbou.fatima_zahra@courrier.uqam.ca


## Auteurs

Fatima zahra kabbou, Nour Abdou, Hamadache Hassina
