import java.util.ArrayList;
import java.util.List;

public class Joueur {

    private String nom;
    private int pv;
    private int vitesse;
    private List<Sort> sorts = new ArrayList<>();

    public Joueur(String nom, int pv, int vitesse) {
        this.nom = nom;
        this.pv = pv;
        this.vitesse = vitesse;
        // Sorts connus au depart
        sorts.add(new Sort("Expelliarmus", 0));
        sorts.add(new Sort("Wingardium Leviosa", -10));
        sorts.add(new Sort("endoloris", -50));
        sorts.add(new Sort("Stupefix", 20));
    }

    public String getNom() { return nom; }
    public int getPv() { return pv; }
    public int getVitesse() { return vitesse; }
    public List<Sort> getSorts() { return sorts; }
    public boolean estVivant() { return pv > 0; }

    public void subirDegats(int degats) {
        pv = Math.max(0, pv - degats);
    }
}
