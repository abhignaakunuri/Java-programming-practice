public class Main{
    public static void main(String[] args) {
        String s = "Hello";
        String g = "";
        for (int i = 0; i < s.length(); i++) {
            g += s.charAt(i);
        }
        System.out.println(g);
    }
}
