public class ResistanceBand extends Equipment {
    
    private String resistanceLevel;

    
    public ResistanceBand(String name, double price, int stock, String color) {
        super(name, price, stock);
        this.resistanceLevel = color;
    }

    @Override
    public String getDescription() {
        return "Resistance band. Color: " + resistanceLevel;
    }

    @Override
    public double calculateShipping() {
        return 50; //50 pesos shipping rate for resistance bands
    }
   
}