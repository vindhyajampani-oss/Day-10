package com.codegnan.controlstatements;
import java.util.Scanner;
public class CanteenSystem {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int teaPrice = 10, coffeePrice = 15, samosaPrice = 20;
        int teaQuantity = 0, coffeeQuantity = 0, samosaQuantity = 0;
        int choice;
        double taxRate = 0.05;

        do {
            System.out.println("|| ======== Canteen System ======== ||");
            System.out.println("1. View Menu");
            System.out.println("2. Order Items");
            System.out.println("3. View Bill");
            System.out.println("4. Checkout and Exit");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("--------- Menu ---------");
                    System.out.println("1. Tea - $" + teaPrice);
                    System.out.println("2. Coffee - $" + coffeePrice);
                    System.out.println("3. Samosa - $" + samosaPrice);
                    break;

                case 2:
                    System.out.print("Enter item number to order (1-3): ");
                    int item = scanner.nextInt();
                    System.out.print("Enter quantity: ");
                    int quantity = scanner.nextInt();

                    if (quantity <= 0) {
                        System.out.println("Quantity must be greater than 0!");
                        break;
                    }

                    switch (item) {
                        case 1:
                            teaQuantity += quantity;
                            System.out.println(quantity + " tea(s) added.");
                            break;
                        case 2:
                            coffeeQuantity += quantity;
                            System.out.println(quantity + " coffee(s) added.");
                            break;
                        case 3:
                            samosaQuantity += quantity;
                            System.out.println(quantity + " samosa(s) added.");
                            break;
                        default:
                            System.out.println("Invalid item!");
                    }
                    break;

                case 3:
                    int teaTotal = teaQuantity * teaPrice;
                    int coffeeTotal = coffeeQuantity * coffeePrice;
                    int samosaTotal = samosaQuantity * samosaPrice;
                    int subtotal = teaTotal + coffeeTotal + samosaTotal;
                    double tax = subtotal * taxRate;
                    double grandTotal = subtotal + tax;

                    System.out.println("--------- Bill ---------");
                    if (teaQuantity > 0) System.out.println("Tea x " + teaQuantity + " = $" + teaTotal);
                    if (coffeeQuantity > 0) System.out.println("Coffee x " + coffeeQuantity + " = $" + coffeeTotal);
                    if (samosaQuantity > 0) System.out.println("Samosa x " + samosaQuantity + " = $" + samosaTotal);

                    System.out.println("Subtotal: $" + subtotal);
                    System.out.println("Tax (5%): $" + tax);
                    System.out.println("Grand Total: $" + grandTotal);
                    break;

                case 4:
                    System.out.println("Thank you for visiting the Canteen!");
                    break;

                default:
                    System.out.println("Invalid choice! Please try again.");
            }

        } while (choice != 4);  
    }
}
