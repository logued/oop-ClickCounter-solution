package org.example;

public class Main {
    public static void main(String[] args) {
        System.out.println("Click counter solution!");

        ClickCounter clicker = new ClickCounter(9999);

        clicker.display();
        clicker.increment();
        clicker.display();
        clicker.increment();
        clicker.display();

        clicker.undo();
        clicker.display();
    }
}