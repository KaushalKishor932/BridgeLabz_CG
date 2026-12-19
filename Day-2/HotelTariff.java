
public class HotelTariff {
    public static void main(String[] args) {

        char room = 'D';
        int nights = 3;

        boolean peak = true;
        boolean weekend = true;
        boolean breakfast = true;

        double rate = 0;

        switch (room) {
            case 'S':
                rate = 2500;
                break;
            case 'D':
                rate = 4000;
                break;
            case 'U':
                rate = 7000;
                break;
            default:
                System.out.println("Invalid room type");
                return;
        }

        if (peak) {
            rate = rate + (rate * 0.25);
        }

        if (weekend) {
            rate = rate + 500;
        }

        if (breakfast) {
            rate = rate + 350;
        }

        double total = rate * nights;

        System.out.printf("Nightly Rate : Rs %.2f%n", rate);
        System.out.printf("%d-Night Total : Rs %.2f%n", nights, total);
    }
}

