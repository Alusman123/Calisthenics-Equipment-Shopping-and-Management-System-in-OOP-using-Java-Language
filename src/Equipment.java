public abstract class Equipment {

    private static int totalProducts = 0;
    public static final double TAX_RATE = 0.08; // 8% tax rate

    private String name;
    private double price;
    private int stock;

    // Module 4: Constructors
    public Equipment() {
        this("No name", 0, 0);
    }

    public Equipment(String name, double price) {
        this(name, price, 0);
    }

    public Equipment(String name, double price, int stock) {
        this.name = name;
        setPrice(price);
        setStock(stock);
        totalProducts++;    
    }
    // Module 2: static method
     public static int getTotalProducts() {
        return totalProducts;
    }

    public static double computeTax(double amount) {
        return amount * TAX_RATE;
    }

    // Module 5: getters and setters
    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public int getStock() {
        return stock;
    }


     public void setPrice(double price) {
        if (price >= 0) {
            this.price = price;
        } else {
            System.out.println("Price cannot be negative.");
        }
    }

    public void setStock(int stock) {
        if (stock >= 0) {
            this.stock = stock;
        } else {
            System.out.println("Stock cannot be negative.");
        }
    }

    // Module 3: Method overloading 
    public void restock(int quantity) {
        setStock(stock + quantity);
    }

    public void restock(int quantity, double newPrice) {
        setStock(stock + quantity);
        setPrice(newPrice);
    }

    // Module 07: abstract methods
    public abstract String getDescription();

    public abstract double calculateShipping();

    public String toString() {
        return name + " | PHP " + price + " | Stock: " + stock;
    }

}