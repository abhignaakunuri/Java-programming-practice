
class Palindrome {
    public String checkPalindrome(int n) {
        if (n < 0) {
            return "Not a Palindrome";
        }

        int original = n;
        int reverse = 0;

        while (n != 0) {
            int digit = n % 10;
            reverse = reverse * 10 + digit;
            n = n / 10;
        }

        if (original == reverse) {
            return "Palindrome";
        } else {
            return "Not a Palindrome";
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Palindrome p = new Palindrome();

        int n1 = 454;
        String result = p.checkPalindrome(n1);

        System.out.println(result);
    }
}
