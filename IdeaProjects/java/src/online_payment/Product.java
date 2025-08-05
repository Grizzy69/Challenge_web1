package online_payment;

public class Product {
    String name;
    float price;
    float weight;

    public Product(String name, float price, float weight) {
        this.name = name;
        this.price = price;
        this.weight = weight;
    }

    public float calculateShippingCost() {
        float costPerKilo = name.equalsIgnoreCase("carte graphique") || name.equalsIgnoreCase("clavier") ? 75000 : 65000;
        return costPerKilo * weight;
    }

    public float totalPrice() {
        return price + calculateShippingCost();
    }
}