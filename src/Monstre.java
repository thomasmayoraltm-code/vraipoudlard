import java.util.Random;

public class Monstre {

    private String nom;
    private int pv;
    private int vitesse;
    private Random hasard = new Random();

    public Monstre(String nom, int pv, int vitesse) {
        this.nom = nom;
        this.pv = pv;
        this.vitesse = vitesse;
    }

    public String getNom() { return nom; }
    public int getPv() { return pv; }
    public int getVitesse() { return vitesse; }
    public boolean estVivant() { return pv > 0; }

    public void subirDegats(int degats) {
        pv = Math.max(0, pv - degats);
    }

    /** Degats infliges par le monstre (entre 10 et 25). */
    public int attaquer() {
        return 10 + hasard.nextInt(16);
    }
}
