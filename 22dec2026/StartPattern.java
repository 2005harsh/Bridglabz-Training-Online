import java.util.*;
public class StartPattern {
    public static void main(String[] args){
      Scanner sc = new Scanner(System.in);
      int numb = sc.nextInt();
      for(int i = 1;i<=numb;i++){
          for(int j = 1;j <= numb-i;j++){
              System.out.print(" ");
          }
          for(int j = 1;j<= 2*i-1;j++){
              System.out.print("*");
          }
          System.out.println();
      }
    }
}
