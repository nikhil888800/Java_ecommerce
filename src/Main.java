import java.io.*;
import java.util.*;

/*
 * =========================
 * INTERFACE
 * =========================
 */
interface ProductOperations {
    double calculatePrice();
    String getDetails();
}

/*
 * =========================
 * ABSTRACT CLASS
 * =========================
 */
abstract class Product implements ProductOperations, Serializable {

    protected String name;
    protected double price;

    public Product(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public abstract String getCategory();
}

/*
 * =========================
 * ELECTRONICS CLASS
 * =========================
 */
class Electronics extends Product {

    private int warrantyYears;

    public Electronics(String name, double price, int warrantyYears) {
        super(name, price);
        this.warrantyYears = warrantyYears;
    }

    @Override
    public double calculatePrice() {
        return price + (price * 0.18);
    }

    @Override
    public String getDetails() {
        return name + " | Electronics | Warranty: " + warrantyYears +
                " yrs | Final Price: " + calculatePrice();
    }

    @Override
    public String getCategory() {
        return "Electronics";
    }
}

/*
 * =========================
 * CLOTHING CLASS
 * =========================
 */
class Clothing extends Product {

    private String size;

    public Clothing(String name, double price, String size) {
        super(name, price);
        this.size = size;
    }

    @Override
    public double calculatePrice() {
        return price + (price * 0.10);
    }

    @Override
    public String getDetails() {
        return name + " | Clothing | Size: " + size +
                " | Final Price: " + calculatePrice();
    }

    @Override
    public String getCategory() {
        return "Clothing";
    }
}

/*
 * =========================
 * CART CLASS
 * =========================
 */
class Cart implements Serializable {

    private ArrayList<Product> products = new ArrayList<>();

    public void addProduct(Product product) {
        products.add(product);
    }

    public double calculateTotal() {
        double total = 0;
        for (Product p : products) {
            total += p.calculatePrice();
        }
        return total;
    }

    public void showCart() {
        if (products.isEmpty()) {
            System.out.println("Cart is empty!");
            return;
        }

        for (Product p : products) {
            System.out.println(p.getDetails());
        }
        System.out.println("Total Amount: " + calculateTotal());
    }
}

/*
 * =========================
 * FILE HANDLING
 * =========================
 */
class FileManager {

    public static void saveCart(Cart cart) {
        try (ObjectOutputStream oos =
                     new ObjectOutputStream(new FileOutputStream("cart.dat"))) {
            oos.writeObject(cart);
            System.out.println("Cart saved successfully!");
        } catch (IOException e) {
            System.out.println("Error saving cart!");
        }
    }

    public static Cart loadCart() {
        try (ObjectInputStream ois =
                     new ObjectInputStream(new FileInputStream("cart.dat"))) {
            return (Cart) ois.readObject();
        } catch (Exception e) {
            return new Cart();
        }
    }
}

/*
 * =========================
 * MAIN CLASS (CLI)
 * =========================
 */
public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Cart cart = FileManager.loadCart();
        int choice;

        do {
            System.out.println("\n===== ONLINE SHOPPING SYSTEM =====");
            System.out.println("1. Add Electronics");
            System.out.println("2. Add Clothing");
            System.out.println("3. View Cart");
            System.out.println("4. Save Cart");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("\n--- Electronics ---");
                    System.out.println("1. Laptop  | Base Price: 50000");
                    System.out.println("2. Mobile  | Base Price: 20000");
                    System.out.print("Choose item: ");
                    int eChoice = sc.nextInt();

                    if (eChoice == 1) {
                        cart.addProduct(new Electronics("Laptop", 50000, 2));
                        System.out.println("Laptop added to cart!");
                    } else if (eChoice == 2) {
                        cart.addProduct(new Electronics("Mobile", 20000, 1));
                        System.out.println("Mobile added to cart!");
                    } else {
                        System.out.println("Invalid electronics choice!");
                    }
                    break;

                case 2:
                    System.out.println("\n--- Clothing ---");
                    System.out.println("1. T-Shirt | Base Price: 1000 | Size: M");
                    System.out.println("2. Jeans   | Base Price: 2500 | Size: L");
                    System.out.print("Choose item: ");
                    int cChoice = sc.nextInt();

                    if (cChoice == 1) {
                        cart.addProduct(new Clothing("T-Shirt", 1000, "M"));
                        System.out.println("T-Shirt added to cart!");
                    } else if (cChoice == 2) {
                        cart.addProduct(new Clothing("Jeans", 2500, "L"));
                        System.out.println("Jeans added to cart!");
                    } else {
                        System.out.println("Invalid clothing choice!");
                    }
                    break;

                case 3:
                    cart.showCart();
                    break;

                case 4:
                    FileManager.saveCart(cart);
                    break;

                case 5:
                    FileManager.saveCart(cart);
                    System.out.println("Thank you for shopping!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 5);

        sc.close();
    }
}
