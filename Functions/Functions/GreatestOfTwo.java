
class GreatestOfTwo {
    public int greatest(int n, int m) {
        if (n > m) {
            return n;
        } else {
            return m;
        }
    }
}

public class Main {
    public static void main(String[] args) {
        GreatestOfTwo g = new GreatestOfTwo();

        int n1 = 23, n2 = 3;
        int result = g.greatest(n1, n2);

        System.out.println(result);
    }
}
