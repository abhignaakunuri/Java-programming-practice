
class Reverse {
    public int reverse(int n) {
        int result = 0;

        while (n != 0) {
            int digit = n % 10;
            result = result * 10 + digit;
            n = n / 10;
        }

        return result;
    }
}

public class Main {
    public static void main(String[] args) {
        Reverse r = new Reverse();

        int n1 = 456;
        int result = r.reverse(n1);

        System.out.println(result);
    }
}
