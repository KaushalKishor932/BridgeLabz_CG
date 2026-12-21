
import java.util.Scanner;

public class SmartThermostat {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Season (S for Summer, W for Winter): ");
        char season = sc.next().toUpperCase().charAt(0);

        System.out.print("Enter Room Temperature (C): ");
        double temp = sc.nextDouble();

        String mode;
        int target;

        if (season == 'S') {

            if (temp > 28) {
                mode = "High Cool";
                target = 22;
            } 
            else if (temp >= 23) {
                mode = "Eco Cool";
                target = 24;
            } 
            else {
                mode = "Fan Only";
                target = 25;
            }

            System.out.println("Season: Summer");

        } 
        else if (season == 'W') {

            if (temp < 16) {
                mode = "High Heat";
                target = 22;
            } 
            else if (temp <= 22) {
                mode = "Eco Heat";
                target = 20;
            } 
            else {
                mode = "Fan Only";
                target = 25;
            }

            System.out.println("Season: Winter");

        } 
        else {
            System.out.println("Invalid Season!");
            sc.close();
            return;
        }

        System.out.println("Temp: " + temp + " C -> Mode: " + mode);
        System.out.println("Recommended Target Temperature: " + target + " C");

        sc.close();
    }
}
