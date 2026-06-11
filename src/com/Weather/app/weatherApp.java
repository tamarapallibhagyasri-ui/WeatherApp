package com.Weather.app;
import java.util.Scanner;


public class weatherApp {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while(true) {

            System.out.println("\n======================");
            System.out.println("   WEATHER APP MENU");
            System.out.println("======================");
            System.out.println("1. Hyderabad");
            System.out.println("2. Vijayawada");
            System.out.println("3. Visakhapatnam");
            System.out.println("4. Exit");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            if(choice == 4) {
                System.out.println("Exiting... Thank you!");
                break;
            }

            String city = "";

            if(choice == 1) {
                city = "Hyderabad";
            }
            else if(choice == 2) {
                city = "Vijayawada";
            }
            else if(choice == 3) {
                city = "Visakhapatnam";
            }
            else {
                System.out.println("Invalid choice!");
                continue;
            }

            weatherService.getWeather(city);
        }

        sc.close();
    }
}
