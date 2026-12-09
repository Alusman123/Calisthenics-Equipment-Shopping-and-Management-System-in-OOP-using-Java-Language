public class PullUpBar extends Equipment implements Discountable {

    private int maxLoadKg;

    public PullUpBar(String name, double price, int stock, int maxLoadKg) {
        super(name, price, stock);
        this.maxLoadKg = maxLoadKg;
    }

    @Override
    public String getDescription() {
        return "Pull-up bar. Max load: " + maxLoadKg + " kg";
    }

    @Override
    public double calculateShipping() {
        return 50; //50 pesos shipping rate for pull-up bars
    }

    @Override
    public double applyDiscount(double percent) {
        return getPrice() - (getPrice() * percent / 100);
    }
}
