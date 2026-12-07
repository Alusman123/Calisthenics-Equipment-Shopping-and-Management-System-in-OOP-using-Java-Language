public class ResistanceBand extends Equipment {
    
    private String resistanceLevel;

    public ResistanceBand(String name, double price, String resistanceLevel) {
        super(name, price);
        this.resistanceLevel = resistanceLevel;
    }

   
}