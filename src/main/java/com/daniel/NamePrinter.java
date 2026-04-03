package com.daniel;

public class NamePrinter implements Runnable {

    private String nameToPrint;
    private int numberOfPrints;

    NamePrinter (String name, int times) {
        nameToPrint = name;
        numberOfPrints = times;
    }

    @Override
    public void run () {

        for (int i = 0; i < numberOfPrints; i++) {
            System.out.println ("My name is: "+ nameToPrint);
        }
        System.out.println ("---------------------------");
        System.out.println ("As requested, the thread printed the name 35 times.");
    }
    
}
