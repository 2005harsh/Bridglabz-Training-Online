public class BankFilter {
    public static void main(String[] args){
        int[] arr = {500, 0, 1200, 99999, 300};
        int sum = 0;
        int n = arr.length;
        for(int i = 0;i<n;i++){

            if(arr[i] == 0){
                System.out.println("Skipped canceled slip");
                continue;
            }else if(arr[i] == 99999){
                System.out.println("Emergency freeze triggered!");

                break;
            }else{
                sum = sum + arr[i];
            }
        }
        System.out.println("Audited Valid Total: "+sum);
    }
}
