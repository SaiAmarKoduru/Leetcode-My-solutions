
class Solution {
    public int longestSubsequence(String s, int k) {
        int length = 0;
        int bits = 0;
        long value = 0;

        for (int i = s.length() - 1; i >= 0; i--) {

            if (s.charAt(i) == '0') {
                length++;
                bits++;
            } 
            else {
                if (bits < 31) {
                    long power = 1L << bits;

                    if (value + power <= k) {
                        value += power;
                        length++;
                        bits++;
                    }
                }
            }
        }

        return length;
    }
}
