package online_payment;

public class CardPayment extends Payment {
    @Override
    public boolean pay(float amount) {
        System.out.println("Paiement par carte de : " + amount + " Ar");
        return true;
    }
}