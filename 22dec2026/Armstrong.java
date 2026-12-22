import java.util.*;
public class Armstrong {
    public static void main(String[] args){
        int sum = 0;
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();

        int length = String.valueOf(Math.abs((long) num)).length();

        int m = num;
        while(m!=0){
            int n = m%10;
            sum += (n*n*n);
            m = m/10;

        }
        if(sum==num){
            System.out.println(" Given number is Armstrong number : " + sum);
        }
        else{
            System.out.println(" NOT Armstrong number as given number is " + num + " and sum is : " + sum);
        }

    }
}
