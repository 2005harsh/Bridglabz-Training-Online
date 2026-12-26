import java.util.*;
public class FirstRepeating {
    public static void main(String[] args){
        int[] arr = {4,7,2,7,9,2,5};
        int n = arr.length;
        boolean found = false;
        HashSet<Integer> seen = new HashSet<Integer>();
        for(int i = 0;i<n;i++){
            if(seen.contains(arr[i])){
                System.out.println("First repeated Found : " + arr[i] + "(at Position " + (i+1) + ")");
                found = true;
                break;
            }
            seen.add(arr[i]);
        }
        if(!found){
            System.out.println("No prepeating Element !!");
        }
    }
}
