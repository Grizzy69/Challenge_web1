public class Auteur {
    private String id;
    private String prenom;
    private String nom;
    private String nomAuteur;
    private int anneeNaissance;
    private String pays;

    public Auteur(String id, String prenom, String nom, String nomAuteur, int anneeNaissance, String pays) {
        this.id = id;
        this.prenom = prenom;
        this.nom = nom;
        this.nomAuteur = nomAuteur;
        this.anneeNaissance = anneeNaissance;
        this.pays = pays;
    }

    // Getters
    public String getId() { return id; }
    public String getPrenom() { return prenom; }
    public String getNom() { return nom; }
    public String getNomAuteur() { return nomAuteur; }
    public int getAnneeNaissance() { return anneeNaissance; }
    public String getPays() { return pays; }
}
