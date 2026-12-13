package SET3;


public class BalancedParentheses {
    public static void main(String[] args) {

        String s = "{[()]}";

        while (s.contains("()") ||
               s.contains("{}") ||
               s.contains("[]")) {

            s = s.replace("()", "");
            s = s.replace("{}", "");
            s = s.replace("[]", "");
        }

        if (s.isEmpty())
            System.out.println("Balanced");
        else
            System.out.println("Not Balanced");
    }
}
