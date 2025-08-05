package TD;

public class Boisson {
    private String id;
    private String nom;
    private double quantite; // en litre
    private String unite;
    private double prixUnitaire;

    public Boisson(String id, String nom, double quantite, String unite, double prixUnitaire) {
        this.id = id;
        this.nom = nom;
        this.quantite = quantite;
        this.unite = unite;
        this.prixUnitaire = prixUnitaire;
    }

    public String getId() { return id; }
    public String getNom() { return nom; }
    public double getQuantite() { return quantite; }
    public String getUnite() { return unite; }
    public double getPrixUnitaire() { return prixUnitaire; }
}
