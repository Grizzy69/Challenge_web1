package com.java;

public class Main {
    public static void main(String[] args) {
        // Création des clients
        ClientDeBanque c1 = new ClientDeBanque(1, "Rakoto", "Jean", "Tana", "0321234567");
        ClientDeBanque c2 = new ClientDeBanque(2, "Randria", "Marie", "Fianara", "0347654321");

        // Création des comptes associés
        ClasseCompte compte1 = new ClasseCompte("CPT001", 1000.0, c1);
        ClasseCompte compte2 = new ClasseCompte("CPT002", 500.0, c2);

        // Affichage infos
        c1.afficherInfos();
        c2.afficherInfos();

        // Test des méthodes
        compte1.deposer(200);
        compte1.retirer(150);
        compte1.consulterSolde();

        // Virement
        compte1.virer(compte2, 300);
        compte1.consulterSolde();
        compte2.consulterSolde();
    }
}