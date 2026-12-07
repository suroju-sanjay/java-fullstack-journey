package com.corejava;

class Restaurant {

    int restaurantId;
    String restaurantName;
    String managerName;

    void display() {
        System.out.println("Restaurant ID: " + restaurantId);
        System.out.println("Restaurant Name: " + restaurantName);
        System.out.println("Manager Name: " + managerName);
        System.out.println();
    }

    public static void main(String[] args) {

        Restaurant r1 = new Restaurant();
        r1.restaurantId = 101;
        r1.restaurantName = "Paradise";
        r1.managerName = "Sanjay";

        Restaurant r2 = new Restaurant();
        r2.restaurantId = 102;
        r2.restaurantName = "Bawarchi";
        r2.managerName = "Rahul";

        r1.display();
        r2.display();
    }
}