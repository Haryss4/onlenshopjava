package main;

import model.Product;
import service.ProductService;
import java.util.Scanner;

public class OnlineShop {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ProductService service = new ProductService();
        int choice;

        do {
            System.out.println("\n=== ONLINE SHOP MENU ===");
            System.out.println("1. Add Product");
            System.out.println("2. Show Products");
            System.out.println("3. Add Stock");
            System.out.println("4. Sell Product");
            System.out.println("5. Apply Discount");
            System.out.println("0. Exit");
            System.out.print("Choose: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("ID: ");
                    String id = sc.nextLine();
                    System.out.print("Name: ");
                    String name = sc.nextLine();
                    System.out.print("Price: ");
                    double price = sc.nextDouble();
                    System.out.print("Stock: ");
                    int stock = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Category: ");
                    String cat = sc.nextLine();

                    service.addProduct(new Product(id, name, price, stock, cat));
                    break;

                case 2:
                    service.displayAll();
                    break;

                case 3:
                    System.out.print("Product ID: ");
                    id = sc.nextLine();
                    System.out.print("Amount: ");
                    int add = sc.nextInt();
                    service.addStock(id, add);
                    break;

                case 4:
                    System.out.print("Product ID: ");
                    id = sc.nextLine();
                    System.out.print("Quantity: ");
                    int qty = sc.nextInt();
                    service.sellProduct(id, qty);
                    break;

                case 5:
                    System.out.print("Product ID: ");
                    id = sc.nextLine();
                    System.out.print("Discount %: ");
                    double disc = sc.nextDouble();
                    service.applyDiscount(id, disc);
                    break;

                case 0:
                    System.out.println("Bye!");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 0);

        sc.close();
    }
}