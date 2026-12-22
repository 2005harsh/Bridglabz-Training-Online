
public class DiagonalSum {

    public static void main(String args[]) {

        int[][] arr = {
                {10, 20, 30},
                {40, 50, 60},
                {70, 80, 90}
        };

        int n = arr.length;

        int lr = 0;
        int rl = 0;

        for (int i = 0; i < n; i++) {

            lr = lr + arr[i][i];

            rl = rl + arr[i][n - 1 - i];
        }

        System.out.println("Right to left sum is: " + rl);
        System.out.println("Left to right sum is: " + lr);
        System.out.print("Total sum is : " + (rl+lr));
    }
}
