class Solution{
    public static int [] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> map = new HashMap<>(); // element-index
        
        for(int i = 0; i < nums.length; i++) {
            int requiredSum = target - nums[i];
            if(map.containsKey(requiredSum)) {
                return new int[]{map.get(requiredSum), i};
            }
            map.put(nums[i], i);
        }

        return new int[]{};
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna