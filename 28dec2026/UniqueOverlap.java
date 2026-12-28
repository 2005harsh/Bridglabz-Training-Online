
import java.util.*;

public class UniqueOverlap {
    public static void main(String[] args) {
        int[] a = {10, 20, 20, 30, 50};
        int[] b = {20, 30, 30, 40, 50};

        ArrayList<Integer> result = new ArrayList<>();

        int i = 0, j = 0;

        while (i < a.length && j < b.length) {
            if (a[i] < b[j]) {
                i++;
            } else if (a[i] > b[j]) {
                j++;
            } else {
                if (result.isEmpty() || result.get(result.size() - 1) != a[i]) {
                    result.add(a[i]);
                }
                i++;
                j++;
            }
        }

        System.out.println("Unique Shared Codes: " + result);
    }
}
