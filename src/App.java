import java.util.*;

public class App {

    static ArrayList<Equipment> inventory = new ArrayList<>();
    static ArrayList<Equipment> cart = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args){

    inventory.add(new PullUpBar("DoorwayPullUpBar", 1200, 10, 120));
    inventory.add(new ResistanceBand("ResistanceBandSet", 650, 15, "Medium"));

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
        }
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
            return d.applyDiscount(10);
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
    

    






}

