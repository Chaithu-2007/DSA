package SET3;


public class LongestPalindrome {
    public static void main(String[] args) {
        String s = "babad";

        int start = 0;
        int max = 0;

        for (int i = 0; i < s.length(); i++) {

            int left = i;
            int right = i;

            while (left >= 0 && right < s.length() &&
                   s.charAt(left) == s.charAt(right)) {
                left--;
                right++;
            }

            int len = right - left - 1;

            if (len > max) {
                max = len;
                start = left + 1;
            }

            left = i;
            right = i + 1;

            while (left >= 0 && right < s.length() &&
                   s.charAt(left) == s.charAt(right)) {
                left--;
                right++;
            }

            len = right - left - 1;

            if (len > max) {
                max = len;
                start = left + 1;
            }
        }

        System.out.println(s.substring(start, start + max));
    }
}
