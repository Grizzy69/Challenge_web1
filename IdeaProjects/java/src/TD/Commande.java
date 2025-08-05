package TD;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Commande {
    private String id;
    private LocalDateTime dateHeure;
    private Client client;
    private List<BoissonCommande> boissonsCommandees;

    public Commande(String id, LocalDateTime dateHeure, Client client) {
        this.id = id;
        this.dateHeure = dateHeure;
        this.client = client;
        this.boissonsCommandees = new ArrayList<>();
    }

    public void ajouterBoisson(BoissonCommande bc) {
        boissonsCommandees.add(bc);
    }

    public List<BoissonCommande> getBoissonsCommandees() {
        return boissonsCommandees;
    }

    public double getTotalLitre() {
        return boissonsCommandees.stream()
                .mapToDouble(BoissonCommande::getTotalLitre)
                .sum();
    }
}
