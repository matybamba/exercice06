public class Personne {
    public static int nbInstances; // compteur global
    public int nbLocal;            // compteur propre à chaque objet

    public Personne() {
        nbInstances++;   // augmente à chaque création
        nbLocal++;       // chaque objet commence à 0 puis devient 1
    }

    public static void main(String[] args) {
        Personne personne1 = new Personne();
        Personne personne2 = new Personne();
        Personne personne3 = new Personne();
        Personne personne4 = new Personne();

        // Affiche uniquement les compteurs de la personne 4
        System.out.println("(" + personne4.nbLocal + "," + Personne.nbInstances + ")");
    }
}
