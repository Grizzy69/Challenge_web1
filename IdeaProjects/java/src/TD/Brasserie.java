package TD;

import java.util.*;
import java.util.stream.Collectors;

public class Brasserie {
    private List<Boisson> boissons = new ArrayList<>();
    private List<Client> clients = new ArrayList<>();
    private List<Commande> commandes = new ArrayList<>();

    public void ajouterBoisson(Boisson b) {
        boissons.add(b);
    }

    public void ajouterClient(Client c) {
        clients.add(c);
    }

    public void ajouterCommande(Commande cmd) {
        commandes.add(cmd);
    }

    public List<Boisson> rechercherProduitsParMotCle(String motCle) {
        return boissons.stream()
                .filter(b -> b.getNom().toLowerCase().contains(motCle.toLowerCase()))
                .collect(Collectors.toList());
    }

    public List<Client> rechercherClients(String cle) {
        return clients.stream()
                .filter(c -> c.getNom().toLowerCase().contains(cle.toLowerCase())
                        || c.getPrenom().toLowerCase().contains(cle.toLowerCase())
                        || (c.getEmail() != null && c.getEmail().toLowerCase().contains(cle.toLowerCase())))
                .collect(Collectors.toList());
    }

    public Map<String, Integer> compterClientsParOperateur() {
        Map<String, Integer> compteur = new HashMap<>();
        for (Client c : clients) {
            if (c.getContact().startsWith("032")) {
                compteur.merge("orange", 1, Integer::sum);
            } else if (c.getContact().startsWith("033")) {
                compteur.merge("telma", 1, Integer::sum);
            } else if (c.getContact().startsWith("034")) {
                compteur.merge("airtel", 1, Integer::sum);
            } else {
                compteur.merge("autre", 1, Integer::sum);
            }
        }
        return compteur;
    }
}
