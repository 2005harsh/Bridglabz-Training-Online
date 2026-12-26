public class MagicSqaure {
    public static void main(String[] args) {
        int[][] arr = {{8,1,6},{3,5,7},{4,9,2}};
        int target = 0;
        boolean isMagic = true;
        int k = arr.length;
        for(int j = 0;j<k;j++){
            target = target + arr[0][j];
        }

        for(int i = 0;i<k;i++){
            int rowt = 0;
            int colt = 0;
            for(int j = 0;j<k;j++){
                rowt += arr[i][j];
                colt += arr[j][i];
            }
            if(rowt != target || colt != target){
                isMagic = false;
                break;
            }
        }
        if(isMagic){
            int diag1 = 0;
            int diag2 = 0;
            for(int i = 0;i<k;i++){
                diag1 += arr[i][i];
                diag2 += arr[i][2-i];
            }
            if(diag1 != target || diag2 != target){
                isMagic = false;
            }
        }
        if(isMagic){
            System.out.println("Magic Square Check: Valid (Target Sum: " + target + ")");
        }else{
            System.out.println("Magic Square Check: INValid (Target Sum: " + target + ")");
        }

    }
}
