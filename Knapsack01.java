public class Knapsack01 {

    static int[][] t = new int[102][1002];


    public static int knapsack(int[] weight, int[] val, int W, int n){

        if(n == 0 || W == 0){
            return 0;
        }else if (t[n][W] != 0) {
            return t[n][W];
            
        }else if (weight[n-1] <= W) {
            return t[n][W] = Math.max(val[n-1] + knapsack(weight, val, W - weight[n-1], n-1), knapsack(weight, val, W, n-1));
        } else {
            return t[n][W] = knapsack(weight, val, W, n-1);
        }
    }

    public static void main(String[] args) {
        int[] weight = {1, 3, 4, 5};
        int[] val = {1, 4, 5, 7};
        int W = 7;
        int n = val.length;
        int result = knapsack(weight, val, W, n);
        System.out.println("Result : " +result);
    }
    
}
