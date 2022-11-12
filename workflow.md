## le modele qu'on a utilisé dans notre workflow est le Feature branching

##  étape 1: 

>>Chaque membre de l'équipe a crée une copie par cloner le projet on utilisant la commande :

                git clone ssh://user@host/path/to/repo.git

## étape 2:

 >> Chaque membre a crée une branche par la commande : 
  
                git checkout -b $feature_name 

>> Cette commande nous a permis à la fois de crée une branche et déplacer le HEAD vers celle-ci

>> Dans notre cas on a crée 3 branches 

           git checkout -b Fati 

	       git checkout -b Hassi 
 
           git  checkout -b nour

## étape 3:

>> On a apporter nos changements de code on faisant des commites et comme le HEAD ce situe 

>> dans les nouvelles branches créer, les changements ou bien les commites aurons lieu dans les 

>> nouvelles branches. Les commandes utilisés sont:

            git add <file> ou (.)

            git commit -am "My feature is ready" 


        
## étape 4:

>> On pousse nos branches avec tout changements déjà fait sur GitLab commande utilisé :

             
	     git push origin $nom_branche  


>> Et à chaque fois quand on veux faire un changement on clone, on déplace le HEAD vers

>> la branch volue et on pousse nos changements. Commandes utilisée:

          git checkout  <nom_branche>

		  git add <nom_fichier> ou (.)

		  git commit -m "message_significatif"

		  git push origin <nom_branch>


## étape 5: 

>> dés qu'on est assuré du fonctionnement de notre code on effectue le dépôt dans la branche 

>> master on utilisant les commandes

           git checkout master        pour déplacer le HEAD dans la branche master 

           git merge <nom_branch>     pour copier les modification faite dans la branche crée 
           
                                      vers la branche master

## étape 6:  

>> création du merge request pour que l'équipe voit le changement que chaque memdre veut le merger dans la branch master


## étape 7:  Révision du code et le merge dans la branche master

>> l'équipe révise et décide de merger ou bien modifier ou bien refuser le merge si les exigences demander par l'auteur du sprint non pas respecter
