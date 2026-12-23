
class Solution {
    public int rearrangeCharacters(String s, String target) {

        int[] freqS = new int[26];
        int[] freqTarget = new int[26];

        
        for (char ch : s.toCharArray()) {
            freqS[ch - 'a']++;
        }

        
        for (char ch : target.toCharArray()) {
            freqTarget[ch - 'a']++;
        }

        int ans = Integer.MAX_VALUE;

       
        for (int i = 0; i < 26; i++) {

            if (freqTarget[i] > 0) {
                ans = Math.min(ans, freqS[i] / freqTarget[i]);
            }
        }

        return ans;
    }
}
