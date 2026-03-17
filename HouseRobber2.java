package day2;
public class HouseRobber2 {

    static int robHelp(int[] arr) {
        int n = arr.length;

        if (n == 1) return arr[0];
        if (n == 2) return Math.max(arr[0], arr[1]);

        int[] dp = new int[n];
        dp[0] = arr[0];
        dp[1] = Math.max(arr[0], arr[1]);

        for (int i = 2; i < n; i++) {
            int take = dp[i - 2] + arr[i];
            int notTake = dp[i - 1];
            dp[i] = Math.max(take, notTake);
        }

        return dp[n - 1];
    }

    public int rob(int[] nums) {

        if (nums.length == 0) return 0;
        if (nums.length == 1) return nums[0];

        int n = nums.length;

        int[] arr1 = new int[n - 1]; // houses 0 to n-2
        int[] arr2 = new int[n - 1]; // houses 1 to n-1

        for (int i = 0; i < n - 1; i++) {
            arr1[i] = nums[i];
            arr2[i] = nums[i + 1];
        }

        int ans1 = robHelp(arr1);
        int ans2 = robHelp(arr2);

        return Math.max(ans1, ans2);
    }

    public static void main(String[] args) {
        HouseRobber2 obj = new HouseRobber2();

        int[] nums = {2, 7, 9, 3, 1};

        int result = obj.rob(nums);

        System.out.println("Maximum money robbed: " + result);
    }
}