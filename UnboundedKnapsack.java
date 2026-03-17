public class UnboundedKnapsack {

    static int unboundedKnapsack(int[] weights, int[] values, int capacity) {

        int n = weights.length;
        int[][] dp = new int[n + 1][capacity + 1];

        for (int i = 1; i <= n; i++) {
            for (int w = 0; w <= capacity; w++) {

                if (weights[i - 1] <= w) {
                    dp[i][w] = Math.max(
                        values[i - 1] + dp[i][w - weights[i - 1]],
                        dp[i - 1][w]
                    );
                } else {
                    dp[i][w] = dp[i - 1][w];
                }

            }
        }

        return dp[n][capacity];
    }

    public static void main(String[] args) {

        int[] weights = {1, 2, 3};
        int[] values = {2, 3, 4};
        int capacity = 3;

        int ans = unboundedKnapsack(weights, values, capacity);

        System.out.println(ans);
    }
}