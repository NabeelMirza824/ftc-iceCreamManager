package com.findthatcream.exceptionfileio;

import java.util.List;
import java.util.Scanner;

/**
 * Main entry point for the FTC Ice Cream Product Manager.
 * Provides a console menu for managing the product catalog.
 *
 * <p>HOW THIS FITS INTO FINDTHATCREAM: This simulates the admin panel
 * that will be built as a JWT-secured REST API in Project 22.</p>
 *
 * <p>OOP CONCEPTS DEMONSTRATED: Exception handling in practice —
 * checked and unchecked exceptions caught and displayed to the user.</p>
 *
 * <p>SPRING BOOT CONNECTION: This menu maps directly to the REST endpoints
 * in Project 20 — each menu option becomes a controller method.</p>
 *
 * @author Nabeel Mirza
 * @version 1.0.0
 */
public class ProductManagerApp {

    public static void main(String[] args) {
        // create file manager — this is our data access layer
        ProductFileManager manager = new ProductFileManager();
        // scanner reads user input from the console
        Scanner scanner = new Scanner(System.in);
        // flag to keep the menu running
        boolean running = true;

        System.out.println("=== FindThatCream Product Manager ===");

        while (running) {
            // print menu options
            System.out.println("\n1. Add Product");
            System.out.println("2. List All Products");
            System.out.println("3. Find by Flavor");
            System.out.println("4. List by Brand");
            System.out.println("5. Delete Product");
            System.out.println("6. Save to File");
            System.out.println("7. Load from File");
            System.out.println("8. Exit");
            System.out.print("Choose an option: ");

            // read user choice as a String to avoid Scanner int bugs
            String choice = scanner.nextLine();

            switch (choice) {
                case "1" -> addProduct(manager, scanner);
                case "2" -> listAll(manager);
                case "3" -> findByFlavor(manager, scanner);
                case "4" -> listByBrand(manager, scanner);
                case "5" -> deleteProduct(manager, scanner);
                case "6" -> saveToFile(manager);
                case "7" -> loadFromFile(manager);
                case "8" -> {
                    System.out.println("Goodbye!");
                    running = false;
                }
                default -> System.out.println("Invalid option. Try again.");
            }
        }
        scanner.close();
    }

    private static void addProduct(ProductFileManager manager, Scanner scanner) {
        try {
            // get product details from user
            System.out.print("Enter ID: ");
            int id = Integer.parseInt(scanner.nextLine());

            System.out.print("Enter Brand: ");
            String brand = scanner.nextLine();

            System.out.print("Enter Flavor Name: ");
            String flavorName = scanner.nextLine();

            System.out.print("Gluten-Free? (true/false): ");
            boolean isGlutenFree = Boolean.parseBoolean(scanner.nextLine());

            System.out.print("Soy-Free? (true/false): ");
            boolean isSoyFree = Boolean.parseBoolean(scanner.nextLine());

            System.out.print("Nut-Free? (true/false): ");
            boolean isNutFree = Boolean.parseBoolean(scanner.nextLine());

            // create product object and add it
            IceCreamProduct product = new IceCreamProduct(id, brand, flavorName,
                    isGlutenFree, isSoyFree, isNutFree);
            manager.addProduct(product);

        } catch (InvalidProductException e) {
            // unchecked — caught here to show user a clean error message
            System.out.println("Invalid product: " + e.getMessage());
        } catch (NumberFormatException e) {
            // thrown if user types letters instead of a number for ID
            System.out.println("ID must be a number.");
        }
    }
    private static void listAll(ProductFileManager manager) {
        try {
            // display all products in the catalog
            manager.listAllProducts();
        } catch (ProductNotFoundException e) {
            // thrown if catalog is empty
            System.out.println("Catalog is empty: " + e.getMessage());
        }
    }

    private static void findByFlavor(ProductFileManager manager, Scanner scanner) {
        try {
            // get flavor name from user
            System.out.print("Enter Flavor Name: ");
            String flavorName = scanner.nextLine();

            // find and display the product
            IceCreamProduct product = manager.findByFlavor(flavorName);
            System.out.println("Found: " + product);

        } catch (ProductNotFoundException e) {
            // thrown if no product matches the flavor name
            System.out.println("Not found: " + e.getMessage());
        }
    }

    private static void listByBrand(ProductFileManager manager, Scanner scanner) {
        try {
            // get brand name from user
            System.out.print("Enter Brand Name: ");
            String brand = scanner.nextLine();

            // get all products for that brand and display them
            List<IceCreamProduct> results = manager.listByBrand(brand);
            for (IceCreamProduct product : results) {
                System.out.println(product);
            }

        } catch (ProductNotFoundException e) {
            // thrown if no products found for that brand
            System.out.println("Not found: " + e.getMessage());
        }
    }

    private static void deleteProduct(ProductFileManager manager, Scanner scanner) {
        try {
            // get product ID from user
            System.out.print("Enter Product ID to delete: ");
            int id = Integer.parseInt(scanner.nextLine());

            // delete the product
            manager.deleteProduct(id);

        } catch (ProductNotFoundException e) {
            // thrown if no product found with that ID
            System.out.println("Not found: " + e.getMessage());
        } catch (NumberFormatException e) {
            // thrown if user types letters instead of a number
            System.out.println("ID must be a number.");
        }
    }

    private static void saveToFile(ProductFileManager manager) {
        try {
            // save all products in memory to the CSV file
            manager.saveToFile();
        } catch (Exception e) {
            // thrown if file cannot be written
            System.out.println("Error saving file: " + e.getMessage());
        }
    }



    private static void loadFromFile(ProductFileManager manager) {
        try {
            // check if file exists before trying to load using Java NIO
            if (!manager.catalogFileExists()) {
                System.out.println("No saved catalog found.");
                return;
            }
            manager.loadFromFile();
        } catch (Exception e) {
            System.out.println("Error loading file: " + e.getMessage());
        }
    }

}