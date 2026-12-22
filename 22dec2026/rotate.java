public class rotate {
    public static void main(String[] args){
        int[] arr = {10,20,30,40,50,60};
        int n = arr.length;
        int m =7;
        int k = m % n;
        int[] temp = new int[n];
        for(int i = 0;i<n-k;i++){
            temp[i] = arr[i+k];
        }
        for(int  i = 0;i<k;i++){
            temp[n-k+i] = arr[i];
        }
        for(int  i = 0;i<n;i++){
            System.out.print(temp[i]+" ");
        }

    }
}
