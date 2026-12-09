
class CountDigits {
    public int countDigits(int n) {
        if (n == 0) {
            return 1;
        }

        n = Math.abs(n);
        int count = 0;

        while (n != 0) {
            n = n / 10;
            count++;
        }

        return count;
    }
}

public class Main {
    public static void main(String[] args) {
        CountDigits cnt = new CountDigits();

        int n1 = 423024;
        int result = cnt.countDigits(n1);

        System.out.println(result);
    }
}
