/**
 * Point d'entree du jeu "Duel a Poudlard".
 * Lancer : clic droit > Run Java dans VS Code,
 * ou dans le terminal : javac -d out src/*.java  puis  java -cp out Main
 */
public class Main {

    // Vitesse du joueur : plus elle est elevee, plus on joue tot.
    static int vitesseJoueur = 5;

    public static void main(String[] args) {
        Joueur harry = new Joueur("Harry", 100, vitesseJoueur);
        Monstre troll = new Monstre("Troll", 120, 3);
        new Jeu(harry, troll).lancer();
    }
}
