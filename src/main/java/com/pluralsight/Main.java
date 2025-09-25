package com.pluralsight;


import java.util.Scanner;

public class Main {


    public static void main(String[] args) {


        Scanner myScanner = new Scanner(System.in);

        System.out.println("Enter the first number :");
        String input = myScanner.nextLine();

        double firstNumber = Double.parseDouble(input);

        System.out.println("Enter the second number :");
        String secondInput = myScanner.nextLine();

        double secondNumber = Double.parseDouble(secondInput);

        System.out.println("Do you want to add(a), subtract(s), nultiply(m) or divide(d)");
        String operation = myScanner.nextLine();
        if (operation.equals("a")) {
            double totala = firstNumber + secondNumber;
            System.out.println("The total is : " + totala);
        } else if (operation.equals("s")) {
            double totals = firstNumber - secondNumber;
            System.out.println("The total is : " + totals);
        } else if (operation.equals("m")) {
            double totalm = firstNumber * secondNumber;
            System.out.println("The total is : " + totalm);
        } else if (operation.equals("d")) {
            double totald = firstNumber / secondNumber;
            System.out.println("The total is : " + totald);
        }


    }
}
