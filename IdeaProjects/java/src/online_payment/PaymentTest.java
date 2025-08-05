package online_payment;

public class PaymentTest {
    public static void main(String[] args) {
        Product carteGraphique = new Product("carte graphique", 900000, 2.2f);
        Product colis = new Product("colis", 175000, 0.1f);
        Product clavier = new Product("clavier", 50000, 1.1f);

        float total = carteGraphique.totalPrice() + colis.totalPrice() + clavier.totalPrice();
        System.out.println("Total à payer : " + total + " Ar");

        Payment paiement = new CardPayment();
        paiement.pay(total);
    }
}