package com.daniel;



public class Main {
    public static void main(String[] args) {
        Runnable printTheNameGiven = new NamePrinter("JavaBoiDaniel", 35);
        Thread runThisThread = new Thread (printTheNameGiven);

        runThisThread.start();
        
    }
}