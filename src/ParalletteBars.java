public class ParalletteBars extends Equipment {

    private int heightCm;

    public ParalletteBars(String name, double price, int stock, int heightCm) {
        super(name, price, stock);
        this.heightCm = heightCm;
    }

    @Override
    public String getDescription() {
        return "Parallette bars. Height: " + heightCm + " cm.";
    }

    @Override
    public double calculateShipping() {
        return 150;
    }
}