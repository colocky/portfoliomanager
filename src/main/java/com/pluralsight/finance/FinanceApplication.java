package com.pluralsight.finance;

import java.util.Scanner;

public class FinanceApplication {
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        Portfolio portfolio = new Portfolio("My Portfolio", "User");

        boolean running = true;

        while (running) {
            System.out.println();
            System.out.println("What type of asset would you like to add?");
            System.out.println("1) Gold");
            System.out.println("2) Jewelry");
            System.out.println("3) House");
            System.out.println("4) Checking Account");
            System.out.println("5) Credit Card");
            System.out.println("6) Quit");
            System.out.print("Choose an option: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter weight of gold: ");
                    double weight = scanner.nextDouble();
                    scanner.nextLine();

                    Gold gold = new Gold(weight);
                    portfolio.add(gold);
                    break;

                case 2:
                    System.out.print("Enter karat of jewelry: ");
                    double karat = scanner.nextDouble();
                    scanner.nextLine();

                    Jewelry jewelry = new Jewelry(karat);
                    portfolio.add(jewelry);
                    break;

                case 3:
                    System.out.print("Enter year built: ");
                    int yearBuilt = scanner.nextInt();

                    System.out.print("Enter square feet: ");
                    int squareFeet = scanner.nextInt();

                    System.out.print("Enter number of bedrooms: ");
                    int bedrooms = scanner.nextInt();
                    scanner.nextLine();

                    House house = new House(yearBuilt, squareFeet, bedrooms);
                    portfolio.add(house);
                    break;

                case 4:
                    System.out.print("Enter account name: ");
                    String checkingName = scanner.nextLine();

                    System.out.print("Enter account number: ");
                    String checkingAccountNumber = scanner.nextLine();

                    System.out.print("Enter balance: ");
                    double checkingBalance = scanner.nextDouble();
                    scanner.nextLine();

                    CheckingAccount checkingAccount = new CheckingAccount(
                            checkingName,
                            checkingAccountNumber,
                            checkingBalance
                    );

                    portfolio.add(checkingAccount);
                    break;

                case 5:
                    System.out.print("Enter card name: ");
                    String creditName = scanner.nextLine();

                    System.out.print("Enter account number: ");
                    String creditAccountNumber = scanner.nextLine();

                    System.out.print("Enter balance: ");
                    double creditBalance = scanner.nextDouble();
                    scanner.nextLine();

                    CreditCard creditCard = new CreditCard(
                            creditName,
                            creditAccountNumber,
                            creditBalance
                    );

                    portfolio.add(creditCard);
                    break;

                case 6:
                    running = false;
                    break;

                default:
                    System.out.println("Invalid choice.");
                    break;
            }
        }

        System.out.println();
        System.out.println("Total portfolio value: " + portfolio.getValue());
        System.out.println("Most valuable asset: " + portfolio.getMostValuable());
        System.out.println("Least valuable asset: " + portfolio.getLeastValuable());

        scanner.close();
    }
}