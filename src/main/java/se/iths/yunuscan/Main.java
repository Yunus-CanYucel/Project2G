package se.iths.yunuscan;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        List<Product> products = new ArrayList<>();
        boolean running = true;

        while (running) {
            System.out.println("\n--- MENU ---");
            System.out.println("1. Add Product");
            System.out.println("2. List all Products");
            System.out.println("3. View Product Info");
            System.out.println("4. Exit");
            System.out.print("Choose: ");

            String choice = scan.nextLine();

            switch (choice) {
                case "1" -> {
                    System.out.println("\nSelect type:");
                    System.out.println("1. Book");
                    System.out.println("2. Clothes");
                    System.out.println("3. Electronics");
                    System.out.print("Enter number: ");
                    String typeChoice = scan.nextLine();

                    System.out.print("Enter article number: ");
                    int articleNumber = Integer.parseInt(scan.nextLine());

                    System.out.print("Enter title: ");
                    String title = scan.nextLine();

                    System.out.print("Enter price: ");
                    String price = scan.nextLine();

                    System.out.print("Enter description: ");
                    String description = scan.nextLine();

                    Product product = switch (typeChoice) {
                        case "1" -> new Book(articleNumber, title, price, description);
                        case "2" -> new Clothes(articleNumber, title, price, description);
                        case "3" -> new Electronics(articleNumber, title, price, description);
                        default -> {
                            System.out.println("Invalid type. Product not added.");
                            yield null;
                        }
                    };

                    if (product != null) products.add(product);
                }

                case "2" -> {
                    System.out.println("\n--- PRODUCT LIST ---");
                    for (Product p : products) {
                        System.out.println(p.getTitle() + " (" + p.category() + ")");
                    }
                }

                case "3" -> {
                    System.out.print("Enter article number: ");
                    int artNum = Integer.parseInt(scan.nextLine());
                    boolean found = false;
                    for (Product p : products) {
                        if (p.getArticleNumber() == artNum) {
                            System.out.println("--- PRODUCT INFO ---");
                            System.out.println("Title: " + p.getTitle());
                            System.out.println("Price: " + p.getPrice());
                            System.out.println("Description: " + p.getDescription());
                            System.out.println("Category: " + p.category());
                            found = true;
                            break;
                        }
                    }
                    if (!found) System.out.println("No product found.");
                }

                case "4" -> running = false;

                default -> System.out.println("Invalid choice.");
            }
        }

        scan.close();
    }
}