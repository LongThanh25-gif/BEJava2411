package BaiTapModule2;

public class Main {
    public static void main(String[] args) {
        int a = 5;
        int b = 10;
        double kq = (double) a/b;
        System.out.println(kq);

        // ép kiểu hẹp
        int c = 128;
        byte d = (byte) c;
        System.out.println(d);
        System.out.println(c);

        int e = 15;
        byte f = (byte) e; // ép từ int >> byte
        System.out.println(f);
        System.out.println(e);
    }
}
