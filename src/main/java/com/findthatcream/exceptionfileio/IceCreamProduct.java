package com.findthatcream.exceptionfileio;

/**
 * Represents a single ice cream product in the FindThatCream catalog.
 * Stores all product data including brand, flavor name, and allergen flags.
 *
 * <p>HOW THIS FITS INTO FINDTHATCREAM: This is the core data model for the FTC
 * catalog. Every product displayed, searched, or filtered in the app originates
 * from this structure.</p>
 *
 * <p>OOP CONCEPTS DEMONSTRATED: Encapsulation — all fields are private
 * and accessed through public getters and setters.</p>
 *
 * <p>SPRING BOOT CONNECTION: This class will become a JPA {@code @Entity}
 * in Project 21, mapped directly to the ice_cream_products table in MySQL.</p>
 *
 * @author Nabeel Mirza
 * @version 1.0.0
 */
public class IceCreamProduct {

    private int id;
    private String brand;
    private String flavorName;
    private boolean isGlutenFree;
    private boolean isSoyFree;
    private boolean isNutFree;

    public IceCreamProduct(int id, String brand, String flavorName,
                           boolean isGlutenFree, boolean isSoyFree, boolean isNutFree) {
        this.id = id;
        this.brand = brand;
        this.flavorName = flavorName;
        this.isGlutenFree = isGlutenFree;
        this.isSoyFree = isSoyFree;
        this.isNutFree = isNutFree;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getFlavorName() {
        return flavorName;
    }

    public void setFlavorName(String flavorName) {
        this.flavorName = flavorName;
    }

    public boolean isGlutenFree() {
        return isGlutenFree;
    }

    public void setGlutenFree(boolean glutenFree) {
        isGlutenFree = glutenFree;
    }

    public boolean isSoyFree() {
        return isSoyFree;
    }

    public void setSoyFree(boolean soyFree) {
        isSoyFree = soyFree;
    }

    public boolean isNutFree() {
        return isNutFree;
    }

    public void setNutFree(boolean nutFree) {
        isNutFree = nutFree;
    }

    @Override
    public String toString() {
        return "[" + id + "] " + brand + " - " + flavorName +
                " | Gluten-Free: " + isGlutenFree +
                " | Soy-Free: " + isSoyFree +
                " | Nut-Free: " + isNutFree;
    }
}