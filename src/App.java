import java.util.*;

public class App {

    static ArrayList<Equipment> inventory = new ArrayList<>();
    static ArrayList<Equipment> cart = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args){

    inventory.add(new PullUpBar("DoorwayPullUpBar", 1200, 10, 120));
    inventory.add(new ResistanceBand("ResistanceBand", 650, 15, "Red"));
    inventory.add(new ParalletteBars("ParalletteBars", 800, 5, 25));

    int choice = -1;
        while (choice != 0) {
            showMenu();
            choice = sc.nextInt(); // lets the User Input their choice

            if (choice == 1) {
                showEquipment();
            } else if (choice == 2) {
                addToCart();
            } else if (choice == 3) {
                viewCart();
            } else if (choice == 4) {
                checkout();
            } else if (choice == 5) {
                addNewEquipment();
            } else if (choice == 6) {
                restockEquipment();
            } else if (choice == 0) {
                System.out.println("Thank you!");
            } else {
                System.out.println("Invalid choice.");
            }
        }

        // Methods designing
    }

    // Customer methods
    static void showMenu() { 
        System.out.println("\n=== CALISTHENICS EQUIPMENT SHOP ===");
        System.out.println("1. View equipment");
        System.out.println("2. Add to cart");
        System.out.println("3. View cart");
        System.out.println("4. Checkout");
        System.out.println("5. Add new equipment (Admin)");
        System.out.println("6. Restock equipment (Admin)");
        System.out.println("0. Exit");
        System.out.print("Choose: ");
    }

    static void showEquipment() {
        System.out.println("=== AVAILABLE EQUIPMENT ===");
        for (int i = 0; i < inventory.size(); i++) { 
            Equipment e = inventory.get(i);
            System.out.println((i + 1) + ". " + e);

            // Module 9: Polymorphism (each type gives its own description)
            System.out.println("   " + e.getDescription());
        }
        System.out.println("Total products: " + Equipment.getTotalProducts());
    }

    static void addToCart() {
        showEquipment();
        System.out.print("Enter item number: ");
        int number = sc.nextInt();

        if (number < 1 || number > inventory.size()) {
            System.out.println("Item not found.");
            return;
        }

        Equipment e = inventory.get(number - 1);
        if (e.getStock() > 0) { // check the stock if not empty
            cart.add(e);
            e.setStock(e.getStock() - 1);  // decrease the stock by 1
            System.out.println(e.getName() + " added to cart.");
        } else {
            System.out.println("Out of stock.");
        }
    }

    // Returns the price after discount (only Discountable items get 10% off)
    static double getFinalPrice(Equipment e) {
        if (e instanceof Discountable) {
            Discountable d = (Discountable) e;
            return d.applyDiscount(10);  // I assign it here
        }
        return e.getPrice();
    }

    static void viewCart() {
        System.out.println("\n--- YOUR CART ---");
        if (cart.size() == 0) {
            System.out.println("Cart is empty.");
            return;
        }
        for (Equipment e : cart) {
            System.out.printf("%s - PHP %.2f%n", e.getName(), getFinalPrice(e));
        }
        System.out.println("(10% discount on Discountable items)");
    }

    static void checkout() {
        if (cart.size() == 0) {
            System.out.println("Cart is empty.");
            return;
        }

        double subTotal = 0;
        for (Equipment e : cart) {
            subTotal += getFinalPrice(e);  //
        }
        double tax = Equipment.computeTax(subTotal); // use the constructor in Equip
        double shipping = 0;
        for (Equipment e : cart) {
            shipping += e.calculateShipping();
        }
        double Total = subTotal + tax + shipping;

        System.out.printf("Subtotal: PHP %.2f%n", subTotal);
        System.out.printf("Tax: PHP %.2f%n", tax);
        System.out.printf("Shipping: PHP %.2f%n", shipping);
        System.out.printf("Grand Total: PHP %.2f%n", Total);

        System.out.println("Pay with: 1. Cash  2. GCash");
        System.out.print("Choose: ");
        int method = sc.nextInt();

        // Module 9: Polymorphism (one Payable variable, different classes)
        Payable payment;
        if (method == 1) {
            payment = new Cash();
        } else {
            payment = new GCash();
        }
        payment.pay(Total);
        
        // Clear the cart after checkout
        cart.clear();
        System.out.println("Thank you for your purchase!");
    }

    // Admin methods
    static void addNewEquipment() {
        System.out.println("1. Pull-up Bar  2. Parallette Bars  3. Resistance Band");
        System.out.print("Type: ");
        int type = sc.nextInt();
        sc.nextLine(); // consume the newline

        System.out.print("Name: ");
        String name = sc.nextLine();
        System.out.print("Price: ");
        double price = sc.nextDouble();
        System.out.print("Stock: ");
        int stock = sc.nextInt();

        if (type == 1) {
            System.out.print("Max load (kg): ");
            int load = sc.nextInt();
            inventory.add(new PullUpBar(name, price, stock, load));
        } else if (type == 2) {
            System.out.print("Length (cm): ");
            int height = sc.nextInt();
            inventory.add(new ParalletteBars(name, price, stock, height));
        } else if (type == 3) {
            System.out.print("Color: ");
            String color = sc.nextLine();
            inventory.add(new ResistanceBand(name, price, stock, color));
        } else {
            System.out.println("Invalid type.");
            return;
        }
        System.out.println("Equipment added.");
    }

      static void restockEquipment() {
        showEquipment();
        System.out.print("Enter item number: ");
        int number = sc.nextInt();

        if (number < 1 || number > inventory.size()) {
            System.out.println("Item not found.");
            return;
        }

        Equipment e = inventory.get(number - 1);
        System.out.print("Quantity to add: ");
        int quantity = sc.nextInt();

        System.out.print("Change the price too? 1. Yes  2. No: ");
        int answer = sc.nextInt();

        // Module 3: Method overloading 
        if (answer == 1) {
            System.out.print("New price: ");
            double newPrice = sc.nextDouble();
            e.restock(quantity, newPrice);
        } else {
            e.restock(quantity);
        }
        System.out.println("Updated: " + e);
    }










    

    






}

