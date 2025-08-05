package TD;

import java.time.LocalDateTime;

public class Main {
    public static void main(String[] args) {
        Brasserie brasserie = new Brasserie();

        Boisson coca = new Boisson("B1", "Coca", 1.5, "L", 2000);
        Boisson fanta = new Boisson("B2", "Fanta", 0.25, "L", 1500);

        brasserie.ajouterBoisson(coca);
        brasserie.ajouterBoisson(fanta);

        Client client = new Client("C1", "Rakoto", "Jean", "0341234567", "rakoto@gmail.com");
        brasserie.ajouterClient(client);

        Commande commande = new Commande("CMD1", LocalDateTime.now(), client);
        commande.ajouterBoisson(new BoissonCommande("BC1", coca, 1));
        commande.ajouterBoisson(new BoissonCommande("BC2", fanta, 1));

        brasserie.ajouterCommande(commande);

        System.out.println("Litres dans la commande : " + commande.getTotalLitre() + " L");
        System.out.println("Clients avec numéro Airtel : " + brasserie.compterClientsParOperateur().get("airtel"));
    }
}