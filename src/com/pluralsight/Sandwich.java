package com.pluralsight;

import java.util.ArrayList;

public class Sandwich {


    private String name;
    private int size;
    private String bread;
    private ArrayList<String> toppings = new ArrayList<>();


    public Sandwich(String name, int size, String bread) {
        this.name = name;
        this.size = size;
        this.bread = bread;
    }

    public String getName() {
        return name;
    }

    public int getSize() {
        return size;
    }

    public String getBread() {
        return bread;
    }


    public ArrayList<String> getToppings() {
        return toppings;
    }
    public void addTopping(String topping) {
        toppings.add(topping);
    }
    public void removeTopping(String topping) {
        toppings.remove(topping);
    }
    public void setToppings(ArrayList<String> toppings) {
        this.toppings = toppings;
    }

}
