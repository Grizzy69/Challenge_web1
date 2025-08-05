package TD;

public class Client {
    private String id;
    private String nom;
    private String prenom;
    private String contact;
    private String email;

    public Client(String id, String nom, String prenom, String contact, String email) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.contact = contact;
        this.email = email;
    }

    public String getId() { return id; }
    public String getNom() { return nom; }
    public String getPrenom() { return prenom; }
    public String getContact() { return contact; }
    public String getEmail() { return email; }
}