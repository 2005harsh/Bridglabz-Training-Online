
import java.util.Scanner;

public class HotelTariff {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        char room;
        int nights;
        double base = 0, rate, total;

        System.out.print("Enter room type (S/D/U): ");
        room = sc.next().charAt(0);

        System.out.print("Enter number of nights: ");
        nights = sc.nextInt();

        System.out.print("Peak Season (true/false): ");
        boolean peak = sc.nextBoolean();

        System.out.print("Weekend (true/false): ");
        boolean weekend = sc.nextBoolean();

        System.out.print("Breakfast (true/false): ");
        boolean breakfast = sc.nextBoolean();


        if (room == 'S' || room == 's') {
            base = 2500;
        }
        else if (room == 'D' || room == 'd') {
            base = 4000;
        }
        else if (room == 'U' || room == 'u') {
            base = 7000;
        }
        else {
            System.out.println("Invalid Room Type");
            sc.close();
            return;
        }


        if (peak) {
            base = base + (base * 0.25);
        }


        rate = base;

        if (weekend) {
            rate = rate + 500;
        }

        if (breakfast) {
            rate = rate + 350;
        }


        total = rate * nights;

        System.out.printf("Nightly Rate : Rs %.2f%n", rate);
        System.out.printf("%d-Night Total: Rs %.2f%n", nights, total);

        sc.close();
    }
}
