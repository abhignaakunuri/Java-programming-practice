
class GreatestOfThree {
    public int greatest(int n, int m, int q) {
        if (n >= m && n >= q) {
            return n;
        } else if (m >= n && m >= q) {
            return m;
        } else {
            return q;
        }
    }
}

public class Main {
    public static void main(String[] args) {
        GreatestOfThree g = new GreatestOfThree();

        int n1 = 23, n2 = 3, n3 = 7;
        int result = g.greatest(n1, n2, n3);

        System.out.println(result);
    }
}
