package TD;

public class BoissonCommande {
    private String id;
    private Boisson boisson;
    private int quantite;

    public BoissonCommande(String id, Boisson boisson, int quantite) {
        this.id = id;
        this.boisson = boisson;
        this.quantite = quantite;
    }

    public String getId() { return id; }
    public Boisson getBoisson() { return boisson; }
    public int getQuantite() { return quantite; }

    public double getTotalLitre() {
        return boisson.getQuantite() * quantite;
    }
}
