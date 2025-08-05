import java.time.LocalDate;
import java.util.Set;

public class main {
    public static void main(String[] args) {
        Auteur auteur1 = new Auteur("A1", "Jean", "Martin", "J. Martin", 1980, "France");
        Livre livre1 = new Livre("L1", "Le Mystère", 300, LocalDate.of(2020, 5, 20),
                "Un grand mystère se dévoile", Set.of("thriller", "policier"), auteur1);

        Bibliotheque biblio = new Bibliotheque("B1", "Bibliothèque Centrale", "123 Rue des livres", "Antananarivo");
        biblio.ajouterLivre(livre1);

        System.out.println("Liste des livres :");
        biblio.getLivresTriesParTitre().forEach(System.out::println);
    }
}