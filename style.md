# Style Java

Le style doit être uniforme et suivre les standards du langage utilisé, comme [Java Coding Conventions pour Java](https://www.oracle.com/technetwork/java/codeconventions-150003.pdf).

### Notes générales
+ Pas d'accents sur les lettres
+ Espaces >>> tabs
+ 10 lignes de codes par fonctions/methodes ET LE MAIN
+ Les classes n'ont qu'une seule responsabilite
+ Responsabilité de la classe dans le nom
+ Erreurs de systèmes doivent être gérés par le logiciel
+ README le nom du fichier qui résume le contenu du répertoire


### Les commentaires
``` java
// commentaires dans le code
/*
* Cette methode...
*/
```
Toutes les fichiers devraient avoir un commentaire de style-c, avec la date, le cours et une petite description du but du programme.

### Les variables
``` java
type variableNom = valeur;
final int myNum = 15;
String[] cars = {"Volvo", "BMW", "Ford", "Mazda"};
int[][] myNumbers = { {1, 2, 3, 4}, {5, 6, 7} };
```

### Les opérateurs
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

### Les boucles
```java
if (condition) {
  // block de code 
} else if (condition2) {
  // block de code
} else {
  // block de code
}
```
```java
variable = (condition) ? expressionTrue :  expressionFalse;
```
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

### Les méthodes
```java
static void maMethode() {
    // code
  }
```
# Style adopté

Le style adopté par notre équipe est le style du langage java de base. 
On a utilisé des mots significatifs compréhensibles de la langue française pour les méthodes, les classes, les variables et les constantes.
Pour les classe, le nom doit commencé par une majuscule et pour les méthodes le nom commence par une lettre miniscule. 
On a utilisée la notation hongroise pour les méthodes et les variables.
Pour les constantes, les noms sont en lettres majuscules avec un tiré bas entre chaque mot.
Les déclarations des variables et des constantes se fait au début de chaque classe. 
Ainsi, on a utilisé le java Doc pour les commentaires de chaque méthode et chaque classe.
Dans les méthodes qui contiennent des if avec une seule expression, on n'a pas ajouté les acolades puisque c'est permis dans java.
