
class Solution {
    public String thousandSeparator(int n) {
        StringBuilder sb = new StringBuilder();
        int count = 0;

        if (n == 0) {
            return "0";
        }

        while (n > 0) {
            int digit = n % 10;
            sb.append(digit);
            n = n / 10;
            count++;

            if (count == 3 && n > 0) {
                sb.append(".");
                count = 0;
            }
        }

        return sb.reverse().toString();
    }
}
