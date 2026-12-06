class Solution {
    public String sort(String str) {
        // 1. Convert string to char array
        char[] chars = str.toCharArray();
        
        // 2. Sort the array
        Arrays.sort(chars);
        
        // 3. Convert back to string
        return new String(chars);
    }
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, ArrayList<String>> map = new HashMap<>();

        for(String str : strs) {
            String sorted = sort(str);
            if(map.containsKey(sorted)) {
                map.get(sorted).add(str);
            } else {
                map.put(sorted, new ArrayList<>());
                map.get(sorted).add(str);
            }
        }

        List<List<String>> ans = new ArrayList<>();
        for(List<String> list : map.values()) {
            ans.add(list);
        }

        return ans;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna