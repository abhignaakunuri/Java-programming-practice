
class Prime {
    public String checkPrime(int n) {
        if (n <= 1) {
            return "Not Prime";
        }

        int count = 0;

        for (int i = 2; i < n; i++) {
            if (n % i == 0) {
                count++;
            }
        }

        if (count < 1) {
            return "Prime";
        } else {
            return "Not Prime";
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Prime p = new Prime();

        int n1 = 4;
        String result = p.checkPrime(n1);

        System.out.println(result);
    }
}
