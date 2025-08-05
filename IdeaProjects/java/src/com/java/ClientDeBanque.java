package com.java;

public class ClientDeBanque {
    int id;
    String nom;
    String prenom;
    String adresse;
    String telephone;

    public ClientDeBanque(int id, String nom, String prenom, String adresse, String telephone) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.adresse = adresse;
        this.telephone = telephone;
    }

    public void afficherInfos() {
        System.out.println("Client: " + nom + " " + prenom + ", Adresse: " + adresse + ", Téléphone: " + telephone);
    }
}