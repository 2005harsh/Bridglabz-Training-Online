public class SaddlePoint {
    public static void main(String[] args){
        int[][] arr = {
                {3,7,8},
                {9,11,13},
                {15,16,17}
        };
        int row = arr.length;
        int col = arr[0].length;
        boolean found = false;
        for(int i=0;i<row;i++){
            int min = arr[i][0];
            int colindex = 0;
            for(int j = 1;j<col;j++){
                if(arr[i][j]<min){
                    min = arr[i][j];
                    colindex = j;
                }
            }
            boolean isSaddle = true;
            for(int k = 0;k<row;k++){
                if(arr[k][colindex]>min){
                    isSaddle = false;
                    break;
                }
            }
            if(isSaddle){
                System.out.println("Saddle Point : " + min + "at (Row " + (i+1) + ", col " + (colindex+1) + ")");
                found = true;
                break;
            }
        }
        if(!found){
            System.out.println("No Saddle Point !!! ");
        }
    }
}
