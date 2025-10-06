package com.pluralsight;

import javax.swing.plaf.BorderUIResource;
import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        String[] quotes = {"The only way to do great work is to love what you do. – Steve Jobs",
                "Success is not final, failure is not fatal: it is the courage to continue that counts. – Winston Churchill",
                "In the middle of every difficulty lies opportunity. – Albert Einstein",
                "Don’t watch the clock; do what it does. Keep going. – Sam Levenson",
                "The future belongs to those who prepare for it today. – Malcolm X",
                "Believe you can and you're halfway there. – Theodore Roosevelt",
                "Your time is limited, so don’t waste it living someone else’s life. – Steve Jobs",
                "Do something today that your future self will thank you for.",
                "It always seems impossible until it’s done. – Nelson Mandela",
                "Dream big. Start small. Act now. – Robin Sharma"};

        Scanner scanner = new Scanner(System.in);
        System.out.println();
        boolean anotherQuote = true;
        Random random = new Random();

        while (anotherQuote) {
            try {
                System.out.println("Enter a number (1-10) to display a quote");
                System.out.println("Enter R to choose a random quote");
                System.out.println("Your choice: ");

                String input = scanner.next();

                if (input.equalsIgnoreCase("R")){
                    int randomIndex = random.nextInt(quotes.length);
                    System.out.println(quotes[randomIndex]);
                }else {
                    int index = Integer.parseInt(input);
                    System.out.println(quotes[index - 1]);
                }

                System.out.println("Do you want to see another quote (true/false): ");
                anotherQuote = scanner.nextBoolean();
                if (anotherQuote){
                    anotherQuote = true;
                }else {
                    anotherQuote = false;
                }
            }catch (Exception ex) {
                System.out.println("You entered a number out of range!!!");
                scanner.nextLine();
            }
        }
    }
}
