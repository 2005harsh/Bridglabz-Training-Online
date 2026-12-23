
import java.util.Scanner;

public class RectangleOverlap {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int x1, y1, x2, y2;
        int x3, y3, x4, y4;

        System.out.println("Enter Zone 1 coordinates:");
        x1 = sc.nextInt();
        y1 = sc.nextInt();
        x2 = sc.nextInt();
        y2 = sc.nextInt();

        System.out.println("Enter Zone 2 coordinates:");
        x3 = sc.nextInt();
        y3 = sc.nextInt();
        x4 = sc.nextInt();
        y4 = sc.nextInt();


        int width = Math.min(x2, x4) - Math.max(x1, x3);
        int height = Math.min(y2, y4) - Math.max(y1, y3);


        if (width > 0 && height > 0) {

            int area = width * height;

            System.out.println("Zones Overlap: Yes | Overlap Area: "
                    + area + " sq.m.");

        }
        else {

            System.out.println("Zones Overlap: No | Overlap Area: 0 sq.m.");
        }

        sc.close();
    }
}
