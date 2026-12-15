package SET3;


public class DecimalBinary {
    public static void main(String[] args) {
        int n = 25;
        StringBuilder sb = new StringBuilder();

        if (n == 0) {
            System.out.println(0);
            return;
        }

        while (n > 0) {
            sb.append(n % 2);
            n = n / 2;
        }

        System.out.println(sb.reverse());
    }
}
