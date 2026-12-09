
class Factorial {
    public int factorial(int n) {
        int result = 1;

        for (int i = 1; i <= n; i++) {
            result = result * i;
        }

        return result;
    }
}

public class Main {
    public static void main(String[] args) {
        Factorial fac = new Factorial();

        int n1 = 4;
        int result = fac.factorial(n1);

        System.out.println(result);
    }
}
