
class Square {
    public int square(int n) {
        int result = n * n;
        return result;
    }
}

public class Main {
    public static void main(String[] args) {
        Square s = new Square();

        int n1 = 4;
        int result = s.square(n1);

        System.out.println(result);
    }
}
