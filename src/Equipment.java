public abstract class Equipment {

    private static int totalProducts = 0;
    public static final double TAX_RATE = 0.04; // 4% tax rate

    private String name;
    private double price;
    private int stock;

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
   
     public static int getTotalProducts() {
        return totalProducts;
    }

    public static double computeTax(double amount) {
        return amount * TAX_RATE;
    }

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

    public void restock(int quantity) {
        setStock(stock + quantity);
    }

    public void restock(int quantity, double newPrice) {
        setStock(stock + quantity);
        setPrice(newPrice);
    }

    public abstract String getDescription();

    public abstract double calculateShipping();

    public String toString() {
        return name + " | PHP " + price + " | Stock: " + stock;
    }

}