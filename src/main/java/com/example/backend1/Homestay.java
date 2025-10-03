package com.example.backend1;

public class Homestay {
    private int id;
    private String name;
    private String cityName;
    private int bedrooms;
    private double price;
    private int bathrooms;
    private String description;

    public Homestay(int id, String name, String cityName, int bedrooms, double price, int bathrooms, String description) {
        this.id = id;
        this.name = name;
        this.cityName = cityName;
        this.bedrooms = bedrooms;
        this.price = price;
        this.bathrooms = bathrooms;
        this.description = description;
    }

    @Override
    public String toString() {
        return "ID: " + id + ", Name: " + name + ", City: " + cityName +
                ", Bedrooms: " + bedrooms + ", Bathrooms: " + bathrooms +
                ", Price: " + price + ", Description: " + description;
    }

    // getter
    public int getId() { return id; }
    public String getName() { return name; }
    public String getCityName() { return cityName; }
    public int getBedrooms() { return bedrooms; }
    public double getPrice() { return price; }
    public int getBathrooms() { return bathrooms; }
    public String getDescription() { return description; }
}
