class Solution {
    public int lengthOfLongestSubstring(String s) {
        int max = 0;
        int left = 0;

        HashMap<Character, Integer> map = new HashMap<>();
        for(int right = 0; right < s.length(); right++) {
            char ch = s.charAt(right);
            
            while(map.getOrDefault(ch, 0) > 0) {
                char leftChar = s.charAt(left);
                map.put(leftChar, map.get(leftChar) - 1);
                left++;
            }

            max = Math.max(max, right-left+1);

            map.put(ch, 1);
        }

        return max;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna