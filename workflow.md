## le modele qu'on a utilisé dans notre workflow est le Feature branching

##  étape 1: 

>>Cchaque membre de l'équipe a crée une copie par cloner le projet on utilisant la commande :

 
    git clone https://gitlab.info.uqam.ca/abdou.nour/inf2050-a22-projet-equipe12.git


## étape 2:

 >> Chaque membre a crée une branche par la commande : git checkout -b $branch_name qui nous

  a permis à la fois de crée une branche et déplacer le HEAD vers celle-ci

 >> Dans notre cas on a crée 3 branches 

    "git checkout -b Fati" 
    
     git checkout -b Hass 
 
     git  checkout -b nour

## étape 3:

>> On a apporter nos changements de code on faisant des commites et comme le HEAD ce situe 

dans les nouvelles branches créer les changements ou bien les commites aurons lieu dans les 

nouvelles branches on a utilisé donc:

            git add <file> ou (.)

            git commit -am "My feature is ready"
        
## étape 4:

>> par la commande " git push origin $nom_branche " on pousse nos branches avec tout 

changements déjà fait sur GitLab 

## étape 5: 

>> dés qu'on est assuré du fonctionnement de notre code on effectue le dépôt dans la branche 

main/master on utilisant les commandes:

           "git checkout main"     pour déplacer le HEAD dans le main 

           "git merge <nom_branch>"   pour copier les modifications de la branche créer 
           
           vers la branche main/master

## étape 6:  création d'un merge request pour demander 

## étape 9:  Révision du code et le merge dans la branche master

