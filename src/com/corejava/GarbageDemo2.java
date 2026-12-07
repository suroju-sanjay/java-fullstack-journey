package com.corejava;


public class GarbageDemo2 {

    GarbageDemo2() {
        System.out.println("Object Created");
    }

    protected void finalize() {
        System.out.println("Garbage Collector collected this object");
    }

    public static void main(String[] args) {

        // Request Garbage Collector
        System.gc();

        System.out.println("Main method ended");
    }
}
