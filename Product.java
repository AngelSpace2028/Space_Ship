package ie.tudublin;

import processing.data.*;

public class Product {
    private String name;
    private float price;

    public Product(String name, float price) {
        this.name = name;
        this.price = price;
    }

    public String toString() {
        return name + "\t" + price;
    }

    public Product(TableRow tr) {
        this(tr.getString("Name"), tr.getFloat("Price"));
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public float getPrice() { return price; }
    public void setPrice(float price) { this.price = price; }
}
