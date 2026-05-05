package com.findthatcream.exceptionfileio;

import java.util.ArrayList;
import java.util.List;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.BufferedReader;
import java.io.FileReader;

/**
 * Handles all file I/O and catalog operations for ice cream products.
 * Reads and writes product data to a CSV file with full exception handling.
 *
 * <p>HOW THIS FITS INTO FINDTHATCREAM: This is the data access layer for
 * the catalog — the direct predecessor to the Spring Data JPA repository
 * that will replace it in Project 21.</p>
 *
 * <p>OOP CONCEPTS DEMONSTRATED: Encapsulation, single responsibility,
 * checked and unchecked exception handling, try-with-resources.</p>
 *
 * <p>SPRING BOOT CONNECTION: This class is replaced by a JPA Repository
 * interface in Project 21. The method names map directly —
 * findByFlavor becomes a JPQL query, saveToFile becomes a database write.</p>
 *
 * @author Nabeel Mirza
 * @version 1.0.0
 */
public class ProductFileManager {

    private List<IceCreamProduct> products = new ArrayList<>();
    private final String FILE_PATH = "products.csv";

    public void addProduct(IceCreamProduct product) {
        // validate brand — null check first, then check if blank after trimming whitespace
        if (product.getBrand() == null || product.getBrand().trim().isEmpty()) {
            throw new InvalidProductException("Brand cannot be blank.");
        }
        // validate flavor name
        if (product.getFlavorName() == null || product.getFlavorName().trim().isEmpty()) {
            throw new InvalidProductException("Flavor name cannot be blank.");
        }
        // validate id — must be a positive number
        if (product.getId() <= 0) {
            throw new InvalidProductException("ID must be a positive number.");
        }
        // all validation passed — add product to the in-memory list
        products.add(product);
        System.out.println("Product added: " + product);
    }

    public IceCreamProduct findByFlavor(String flavorName) throws ProductNotFoundException {
        // loop through every product in memory
        for (IceCreamProduct product : products) {
            // case-insensitive match — never use == for String comparison
            if (product.getFlavorName().equalsIgnoreCase(flavorName)) {
                return product;
            }
        }
        // only reached if no match found after full loop
        throw new ProductNotFoundException("No product found with flavor: " + flavorName);
    }

    public List<IceCreamProduct> listByBrand(String brand) throws ProductNotFoundException {
        // temporary list to collect all matching products
        List<IceCreamProduct> result = new ArrayList<>();
        for (IceCreamProduct product : products) {
            // case-insensitive brand match
            if (product.getBrand().equalsIgnoreCase(brand)) {
                result.add(product);
            }
        }
        // if nothing was collected, brand doesn't exist in catalog
        if (result.isEmpty()) {
            throw new ProductNotFoundException("No products found for brand: " + brand);
        }
        return result;
    }

    public void deleteProduct(int id) throws ProductNotFoundException {
        // store the product to delete — can't remove while looping
        IceCreamProduct toDelete = null;
        for (IceCreamProduct product : products) {
            if (product.getId() == id) {
                // found it — store reference and exit loop
                toDelete = product;
                break;
            }
        }
        // if still null after loop, no product had that id
        if (toDelete == null) {
            throw new ProductNotFoundException("No product found with ID: " + id);
        }
        // safe to remove now that we're outside the loop
        products.remove(toDelete);
        System.out.println("Product deleted: " + toDelete);
    }

    public void saveToFile() throws Exception {
        // try-with-resources — file closes automatically when block finishes
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_PATH))) {
            // loop through every product in memory
            for (IceCreamProduct product : products) {
                // write each product as one CSV line with fields separated by commas
                writer.write(product.getId() + "," +
                        product.getBrand() + "," +
                        product.getFlavorName() + "," +
                        product.isGlutenFree() + "," +
                        product.isSoyFree() + "," +
                        product.isNutFree());
                // move to next line in the file
                writer.newLine();
            }
            System.out.println("Products saved to " + FILE_PATH);
        }
    }

    public void loadFromFile() throws Exception {
        // clear current in-memory list before loading from file
        products.clear();
        // try-with-resources — file closes automatically when block finishes
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_PATH))) {
            String line;
            // read one line at a time until end of file
            while ((line = reader.readLine()) != null) {
                // split the CSV line into individual values by comma
                String[] parts = line.split(",");
                // reconstruct each IceCreamProduct from the CSV values
                IceCreamProduct product = new IceCreamProduct(
                        Integer.parseInt(parts[0]),  // id
                        parts[1],                    // brand
                        parts[2],                    // flavorName
                        Boolean.parseBoolean(parts[3]), // isGlutenFree
                        Boolean.parseBoolean(parts[4]), // isSoyFree
                        Boolean.parseBoolean(parts[5])  // isNutFree
                );
                // add reconstructed product to in-memory list
                products.add(product);
            }
            System.out.println("Products loaded from " + FILE_PATH);
        }
    }

    public void listAllProducts() throws ProductNotFoundException {
        // check if catalog is empty before trying to display
        if (products.isEmpty()) {
            throw new ProductNotFoundException("No products in the catalog.");
        }
        // loop and print every product using its toString() method
        for (IceCreamProduct product : products) {
            System.out.println(product);
        }
    }

    public boolean catalogFileExists() {
        // Java NIO — checks if the CSV file exists using Paths and Files
        return java.nio.file.Files.exists(java.nio.file.Paths.get(FILE_PATH));
    }


}