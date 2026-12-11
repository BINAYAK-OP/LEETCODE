class Solution {
    public List<String> wordSubsets(String[] words1, String[] words2) {

        List<String> ans = new ArrayList<>();

        int[] required = new int[26];

        // Step 1: Calculate maximum required frequency
        for(String s : words2) {

            int[] freq = new int[26];

            for(char ch : s.toCharArray()) {
                freq[ch-'a']++;
            }

            for(int i=0; i<26; i++) {
                required[i] = Math.max(required[i], freq[i]);
            }
        }

        // Step 2: Check every word in words1
        for(String s : words1) {

            int[] current = new int[26];

            for(char ch : s.toCharArray()) {
                current[ch-'a']++;
            }

            boolean flag = true;

            for(int i=0; i<26; i++) {
                if(current[i] < required[i]) {
                    flag = false;
                    break;
                }
            }

            if(flag)
                ans.add(s);
        }

        return ans;
    }
}