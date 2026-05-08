# Exercice 06 – Tester les Champs `static` en Java

##  Objectif
Cet exercice a pour but de comprendre la différence entre :
- Les attributs d’instance (propres à chaque objet).
- Les attributs `static` (partagés par toutes les instances d’une classe).

##  Contenu du projet
Le projet contient une classe `Personne` et une méthode `main` qui crée plusieurs objets afin d’illustrer le fonctionnement des compteurs.

### Classe `Personne`
```java
public class Personne {
    public static int nbInstances; // compteur global
    public int nbLocal;            // compteur propre à chaque objet

    public Personne() {
        nbInstances++;   // augmente à chaque création
        nbLocal++;       // chaque objet commence à 0 puis devient 1
    }
}
