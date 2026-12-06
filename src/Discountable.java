public interface Discountable {
    double applyDiscount(double amount);
}

interface Payable {
    void pay(double amount);
}

class Product implements Discountable, Payable {
    private String name;
    private double price;

    public Product(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public double applyDiscount(double amount) {
        return price - amount;
    }

    public void pay(double amount) {
        System.out.println("Paid " + amount + " for " + name);
    }
}



