public interface Discountable {
    double applyDiscount(double percent);
}

interface Payable {
    void pay(double amount);
}

// Module 8: implements Payable
class Cash implements Payable { 

    public void pay(double amount) {
        System.out.printf("Paid PHP %.2f using Cash.%n", amount);
    }
}

// Module 8: implements Payable
class GCash implements Payable {

    public void pay(double amount) {
        System.out.printf("Paid PHP %.2f using GCash.%n", amount);
    }
}


