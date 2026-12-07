/**
 * Sort.java - Un sort que peut lancer un sorcier.
 *
 * TP CONFLIT : la ligne 15 est volontairement celle que
 * l'etudiant A et l'etudiant B vont modifier en meme temps.
 * NE PAS la deplacer !
 */
public class Sort {

    private String nom;
    private int bonus;

    // Puissance de base du sort (TP conflit : ligne 15)
    // Valeur de depart : 30
    private int degats = 30;

    public Sort(String nom, int bonus) {
        this.nom = nom;
        this.bonus = bonus;
    }

    public String getNom() {
        return nom;
    }

    public int getDegats() {
        return degats + bonus;
    }
}
