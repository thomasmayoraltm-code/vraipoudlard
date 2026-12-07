import java.util.List;
import java.util.Scanner;

public class Jeu {

    private Joueur joueur;
    private Monstre monstre;

    public Jeu(Joueur joueur, Monstre monstre) {
        this.joueur = joueur;
        this.monstre = monstre;
    }

    public void lancer() {
        Scanner clavier = new Scanner(System.in);
        System.out.println("=== Duel a Poudlard : " + joueur.getNom()
                + " contre " + monstre.getNom() + " ===");

        // Le plus rapide commence
        boolean tourJoueur = joueur.getVitesse() >= monstre.getVitesse();

        while (joueur.estVivant() && monstre.estVivant()) {
            if (tourJoueur) {
                tourDuJoueur(clavier);
            } else {
                int degats = monstre.attaquer();
                joueur.subirDegats(degats);
                System.out.println(monstre.getNom() + " attaque : -" + degats
                        + " PV (il te reste " + joueur.getPv() + " PV)");
            }
            tourJoueur = !tourJoueur;
        }

        if (joueur.estVivant()) {
            System.out.println("Victoire ! Le " + monstre.getNom() + " est vaincu.");
        } else {
            System.out.println("Defaite... retourne a la bibliotheque.");
        }
    }

    private void tourDuJoueur(Scanner clavier) {
        List<Sort> sorts = joueur.getSorts();
        System.out.println("\nChoisis ton sort :");
        for (int i = 0; i < sorts.size(); i++) {
            System.out.println("  " + (i + 1) + ". " + sorts.get(i).getNom()
                    + " (" + sorts.get(i).getDegats() + " degats)");
        }
        int choix = 0;
        while (choix < 1 || choix > sorts.size()) {
            System.out.print("> ");
            if (!clavier.hasNextInt()) { clavier.next(); continue; }
            choix = clavier.nextInt();
        }
        Sort sort = sorts.get(choix - 1);
        monstre.subirDegats(sort.getDegats());
        System.out.println(sort.getNom() + " touche : -" + sort.getDegats()
                + " PV (il reste " + monstre.getPv() + " PV au monstre)");
    }
}
