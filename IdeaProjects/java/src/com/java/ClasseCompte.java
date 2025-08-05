package com.java;

public class ClasseCompte {
    String numero;
    double solde;
    ClientDeBanque proprietaire;

    public ClasseCompte(String numero, double solde, ClientDeBanque proprietaire) {
        this.numero = numero;
        this.solde = solde;
        this.proprietaire = proprietaire;
    }

    public void deposer(double montant) {
        solde += montant;
        System.out.println("Déposé: " + montant + " - Nouveau solde: " + solde);
    }

    public void retirer(double montant) {
        if (solde >= montant) {
            solde -= montant;
            System.out.println("Retiré: " + montant + " - Nouveau solde: " + solde);
        } else {
            System.out.println("Fonds insuffisants !");
        }
    }

    public void consulterSolde() {
        System.out.println("Solde du compte " + numero + ": " + solde);
    }

    public void virer(ClasseCompte destinataire, double montant) {
        if (solde >= montant) {
            this.retirer(montant);
            destinataire.deposer(montant);
            System.out.println("Virement de " + montant + " vers le compte " + destinataire.numero);
        } else {
            System.out.println("Virement échoué : solde insuffisant.");
        }
    }
}