import java.time.LocalDate;
import java.util.Set;

public class Livre {
    private String id;
    private String titre;
    private int nombrePages;
    private LocalDate dateParution;
    private String resume;
    private Set<String> genres;
    private Auteur auteur;

    public Livre(String id, String titre, int nombrePages, LocalDate dateParution, String resume, Set<String> genres, Auteur auteur) {
        this.id = id;
        this.titre = titre;
        this.nombrePages = nombrePages;
        this.dateParution = dateParution;
        this.resume = resume;
        this.genres = genres;
        this.auteur = auteur;
    }

    // Getters & Setters
    public String getId() { return id; }
    public String getTitre() { return titre; }
    public int getNombrePages() { return nombrePages; }
    public LocalDate getDateParution() { return dateParution; }
    public String getResume() { return resume; }
    public Set<String> getGenres() { return genres; }
    public Auteur getAuteur() { return auteur; }

    // toString()
    @Override
    public String toString() {
        return titre + " par " + auteur.getNomAuteur();
    }
}