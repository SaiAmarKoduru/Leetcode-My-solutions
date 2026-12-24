class Solution {
    public String shiftingLetters(String s, int[] shifts) {
        int n = s.length();
        char[] result = s.toCharArray();

        int shift = 0;

        for (int i = n - 1; i >= 0; i--) {
            shift = (shift + shifts[i]) % 26;

            result[i] = (char) ('a' +
                (result[i] - 'a' + shift) % 26);
        }

        return new String(result);
    }
}