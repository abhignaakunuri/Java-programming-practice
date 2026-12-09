
class EvenOdd {
    public String checkEvenOdd(int n) {
        if (n % 2 == 0) {
            return "Even";
        } else {
            return "Odd";
        }
    }
}

public class Main {
    public static void main(String[] args) {
        EvenOdd eo = new EvenOdd();

        int n1 = 2;
        String result = eo.checkEvenOdd(n1);

        System.out.println(result);
    }
}
