public class ParalletteBars extends Equipment {

    private int lengthCm;

    public ParalletteBars(String name, double price, int stock, int length) {
        super(name, price, stock);
        this.lengthCm = length;
    }

    @Override
    public String getDescription() {
        return "Parallette bars. Length: " + lengthCm + " cm.";
    }

    @Override
    public double calculateShipping() {
        return 150;
    }
}