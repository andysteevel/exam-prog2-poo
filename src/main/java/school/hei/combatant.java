package school.hei;
import java.util.List;

public abstract class combatant {
    private String listTitre;
    private String nom;
    private String premon;
    private float poid;
    private String nom_de_combatant;
    private List<String> titre ;
    private  int points;

    public void combatant1(String premon, String nom, float poid, String nom_de_combatant, String listTitre) {
        this.premon = premon;
        this.nom = nom;
        this.poid = poid;
        this.nom_de_combatant = nom_de_combatant;
        this.listTitre = listTitre;
    }
    public void combatant2(String premon, String nom, float poid, String nom_de_combatant, String listTitre) {
        this.premon = premon;
        this.nom = nom;
        this.poid = poid;
        this.nom_de_combatant = nom_de_combatant;
        this.listTitre = listTitre;
    }



    public String getNom_de_combatant() {
        return nom_de_combatant;
    }

    public void setNom_de_combatant(String nom_de_combatant) {
        this.nom_de_combatant = nom_de_combatant;
    }

    public float getPoid() {
        return poid;
    }

    public void setPoid(float poid) {
        this.poid = poid;
    }

    public String getPremon() {
        return premon;
    }

    public void setPremon(String premon) {
        this.premon = premon;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public List<String> getTitre() {
        return titre;
    }

    public void setTitre(List<String> titre) {
        this.titre = titre;
    }

    public int getPoints() {
        return points;
    }

    public void setPoints(int points) {
        this.points = points;
    }

}