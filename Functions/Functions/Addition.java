
class Addition {
    public int add(int n, int m) {
        int result = n + m;
        return result;
    }
}

public class Main {
    public static void main(String[] args) {
        Addition ad = new Addition();

        int n1 = 3, n2 = 4;
        int result = ad.add(n1, n2);

        System.out.println(result);
    }
}
