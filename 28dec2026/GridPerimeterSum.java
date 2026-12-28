public class GridPerimeterSum {
    public static void main(String[] args){
        int[][] arr = {
                {1,2,3,4},
                {5,6,7,8},
                {9,10,11,12}
        };
        int bordersum = 0;
        int interiorsum = 0;
        int rows = arr.length;
        int col = arr[0].length;
        for(int i = 0;i<rows;i++){
            for(int j = 0;j<col;j++){
                if(i == 0 || i == rows-1|| j==0 || j == col-1){
                    bordersum += arr[i][j];

                }else{
                    interiorsum += arr[i][j];
                }
            }
        }
        System.out.println("Outer Border Sum: " + bordersum);
        System.out.println("Interior Sum: " + interiorsum);
    }

}
