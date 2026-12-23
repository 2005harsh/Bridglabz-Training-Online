import java.util.*;
public class QuadraticEquation {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Input the value of a,b,c :");
        double a = sc.nextDouble();
        double b = sc.nextDouble();
        double c = sc.nextDouble();
        double d;
        double r1;
        double r2;
        if(a ==0){
            System.out.println("NOT A QUADRATIC EQUATION !!...");
        }
        else{
            d = (b * b) - (4 * a *c);
            System.out.println(d);
            if(d > 0){
                System.out.println("TWO REAL ROOTS : ");
                r1 = (-b + Math.sqrt(d))/(2*a);
                r2 = (-b - Math.sqrt(d))/(2*a);
                System.out.println( "ROOT ONE IS : " + r1);
                System.out.println( "ROOT ONE IS : " + r2);
            }else if(d == 0){
                System.out.println(" ONE QUADRATIC EQUATION !!... ");
                r1 = (-b + Math.sqrt(d))/(2*a);
            System.out.println( "ONE ROOT ONE IS : " + r1);
            }else{
                System.out.println(" COMPLEX QUADRATIC EQUATION !!... ");
            }
        }
        sc.close();

    }
    //1sc.close();
}
