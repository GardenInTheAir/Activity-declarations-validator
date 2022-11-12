# Style Java

Le style doit être uniforme et suivre les standards du langage utilise, comme [Java Coding Conventions pour Java](https://www.oracle.com/technetwork/java/codeconventions-150003.pdf).

### notes generales
+ pas d'accents sur les lettres
+ espaces >>> tabs
+ 10 lignes de codes par fonctions/methodes ET LE MAIN
+ les classes n'ont qu'une seule responsabilite
+ responsabilite de la classe dans le nom
+ erreurs de systemes doivent etre gere par le logiciel
+ README le nom du fichier qui resume le contenu du repertoire


### les commentaires
``` java
// commentaires dans le code
/*
* Cette methode...
*/
```
Toutes les fichiers devraient avoir un commentaire de style-c, avec la date, le cours et une petite description du but du programme.

### les variables
``` java
type variableNom = valeur;
final int myNum = 15;
String[] cars = {"Volvo", "BMW", "Ford", "Mazda"};
int[][] myNumbers = { {1, 2, 3, 4}, {5, 6, 7} };
```
### les opérateurs
```
x += 1 //x = x + 1
x -= 2 //x = x - 2
x *= 3 //x = x * 3
x /= 4 //x = x / 4
x %= 5 //x = x % 5
x &= 6 //x = x & 6
x |= 7 //x = x | 7
x ^= 8 //x = x ^ 8
x >= 9 //x = x > 9
x <= 10 //x = x < 10
```
### les boucles
```java
if (condition) {
  // block de code 
} else if (condition2) {
  // block de code
} else {
  // block de code
}
```

variable = (condition) ? expressionTrue :  expressionFalse;

```java
while (condition) {
  // code block 
}
```
```java
do {
  // code block
}
while (condition);
```
```java
for (int i = 0; i < 5; i++) {
  // code block
}
```
```java
for (type variableNom : arrayNom) {
  // code block
}

```

### les methodes
```java
static void maMethode() {
    // code
  }

```
# Style adopté

Le style adopté par notre équipe est le style du langage java de base,on a utilisé
des mots significatifs compréhensibles de la longue française pour les méthodes,les classes ,
les variables et les constantes.
Pour les classe le nom doit commencé par une majuscule et pour les methodes le nom commence par une lettre 
miniscule, on a utilisée la notation hongroise pour les methodes et les variables.
Pour les constantes les noms sont en lettremajusculeavec un tiré bas entre chaque mot.
Les déclaration des variables et des constantes se fait au debut de chaque classe. Ainsi
on a utiliser le java Doc pour les commentaires de chaque méthodes et chaque classes.
dans les methodes qui contient des if avec une seule expression, on a pas ajouter les acolades puisque
c'est permis dans java.