
public class NextDayCalculator {
    public static void main(String[] args) {

        int day = 28;
        int month = 2;
        int year = 2024;

        int days = 0;

        if (month == 1 || month == 3 || month == 5 ||
            month == 7 || month == 8 || month == 10 ||
            month == 12) {
            days = 31;
        }
        else if (month == 4 || month == 6 ||
                 month == 9 || month == 11) {
            days = 30;
        }
        else if (month == 2) {
            if (year % 400 == 0 ||
                (year % 4 == 0 && year % 100 != 0)) {
                days = 29;
            }
            else {
                days = 28;
            }
        }
        else {
            System.out.println("Invalid month");
            return;
        }

        day++;

        if (day > days) {
            day = 1;
            month++;

            if (month > 12) {
                month = 1;
                year++;
            }
        }

        System.out.printf("Next Date: %02d-%02d-%04d%n",day, month, year);
    }
}
