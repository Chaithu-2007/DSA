package SET3;

public class StringCompression {
    public static void main(String[] args) {

        String s = "aaabbccccd";

        StringBuilder res = new StringBuilder();

        int count = 1;

        for (int i = 1; i < s.length(); i++) {

            if (s.charAt(i) == s.charAt(i - 1)) {
                count++;
            } else {
                res.append(s.charAt(i - 1));
                res.append(count);
                count = 1;
            }
        }

        res.append(s.charAt(s.length() - 1));
        res.append(count);

        System.out.println(res);
    }
}