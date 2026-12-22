import java.util.Scanner;

public class inventry {
    public static void  main(String[] args) {
        //Scanner sc = new Scanner(System.in);
        int[] numb = {0,14,0,28,9,0,35};
        int a = 0;
        int n = numb.length;
        for(int i = 0;i<n;i++){

            if(numb[i] != 0){
                numb[a] =numb[i];
                a++;
            }
        }
        while(a<n){
            numb[a] = 0;
            a++;
        }
        for(int i = 0;i<n;i++){
            System.out.print(numb[i]+" ");
        }
    }
}
