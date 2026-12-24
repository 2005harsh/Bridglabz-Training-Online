
import java.util.ArrayList;

public class SpiralMatrix {

    public static void main(String[] args) {

        int[][] arr = {
                {1,  2,  3,  4},
                {5,  6,  7,  8},
                {9,  10, 11, 12},
                {13, 14, 15, 16}
        };

        int top = 0;
        int bottom = arr.length - 1;
        int left = 0;
        int right = arr[0].length - 1;

        ArrayList<Integer> result = new ArrayList<>();

        while (top <= bottom && left <= right) {


            for (int i = left; i <= right; i++) {
                result.add(arr[top][i]);
            }
            top++;


            for (int i = top; i <= bottom; i++) {
                result.add(arr[i][right]);
            }
            right--;


            if (top <= bottom) {
                for (int i = right; i >= left; i--) {
                    result.add(arr[bottom][i]);
                }
                bottom--;
            }


            if (left <= right) {
                for (int i = bottom; i >= top; i--) {
                    result.add(arr[i][left]);
                }
                left++;
            }
        }

        System.out.println("Spiral Order: " + result);
    }
}
