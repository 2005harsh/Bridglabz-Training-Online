public class BestProfitStreak {
    public static void main(String[] args){
        int[] arr = {-4, 3, 2, -1, 5, -6, 4, 2};
        int curSum = arr[0];
        int maxSum = arr[0];
        for(int i = 0;i<arr.length;i++){
            curSum = Math.max(arr[i],curSum + arr[i]);
            maxSum = Math.max(maxSum,curSum);
        }
        System.out.println("Max best streak total is : " +maxSum);

    }
}
