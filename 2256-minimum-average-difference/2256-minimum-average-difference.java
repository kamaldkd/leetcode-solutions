class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;

        long leftSum = 0;
        long rightSum = 0;
        for(int i = 0; i < n; i++) {
            rightSum += nums[i];
        }

        long[] ans = new long[2]; // avg diff, index
        ans[0] = Long.MAX_VALUE;
        for(int i = 0; i < n; i++) {

            leftSum += nums[i];
            rightSum -= nums[i];

            long leftAvg = leftSum / (i + 1);
            long rightAvg = (i != (n - 1)) ? rightSum / (n - i - 1) : 0;
            long diff = Math.abs(leftAvg - rightAvg);

            if(diff < ans[0]) {
                ans[0] = diff;
                ans[1] = i;
            }
        }
        return (int) ans[1];
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna