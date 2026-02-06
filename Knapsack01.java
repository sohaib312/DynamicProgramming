public class Knapsack01 {
    public static int knapsack(int[] weight, int[] val, int W, int n){

        if(n == 0 || W == 0){
            return 0;
        } else if (weight[n-1] <= W) {
            return Math.max(val[n-1] + knapsack(weight, val, W - weight[n-1], n-1), knapsack(weight, val, W, n-1));
        } else {
            return knapsack(weight, val, W, n-1);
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
