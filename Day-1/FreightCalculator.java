
public class FreightCalculator {
    public static void main(String[] args) {

        char zone = 'E';
        double weight = 60;
        double rate = 0;

        boolean hazardous = true;
        boolean priority = true;

        switch (zone) {
            case 'N':
                rate = 12;
                break;
            case 'S':
                rate = 15;
                break;
            case 'E':
                rate = 18;
                break;
            case 'W':
                rate = 14;
                break;
            default:
                System.out.println("Invalid zone");
                return;
        }

        double base = weight * rate;
        double heavy = 0;
        double hazard = 0;

        if (weight > 50) {
            heavy = base * 0.10;
        }

        if (hazardous) {
            hazard = 500;
        }

        double total = base + heavy + hazard;

        if (priority) {
            total = total * 1.25;
        }

        System.out.printf("Zone Base Charge  : Rs %.2f%n", base);
        System.out.printf("Heavy Fee (10%%)   : Rs %.2f%n", heavy);
        System.out.printf("Hazard Escort Fee : Rs %.2f%n", hazard);
        System.out.printf("Priority Total    : Rs %.2f%n", total);
    }
}
