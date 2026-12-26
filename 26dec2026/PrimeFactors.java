import java.util.*;
public class PrimeFactors {
    public static void main(String[] args){
        int n = 1;
        ArrayList<Integer> factors = new ArrayList<>();
        for(int d = 2; d<= Math.sqrt(n);d++){
            while(n % d == 0){
                factors.add(d);
                n = n / d;
            }
        }
        if(n > 1){
            factors.add(n);
        }
        System.out.println("Prime Factors  of 360 are :" + factors );
    }
}
