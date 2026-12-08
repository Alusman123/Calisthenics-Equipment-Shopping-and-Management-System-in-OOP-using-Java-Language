public class ResistanceBand extends Equipment {
    
    private String resistanceLevel;

    
    public ResistanceBand(String name, double price, int stock, String resistanceLevel) {
        super(name, price, stock);
        this.resistanceLevel = resistanceLevel;
    }

    @Override
    public String getDescription() {
        return "Resistance band. Level: " + resistanceLevel;
    }

    @Override
    public double calculateShipping() {
        return 50; //50 pesos shipping rate for resistance bands
    }
   
    //try natin bash terminal
}