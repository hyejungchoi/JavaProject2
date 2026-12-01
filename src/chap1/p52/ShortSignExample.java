package chap1.p52;

public class ShortSignExample {
    public static void main(String[] args) {
        short s = 100;
//      short result = -s;    // 오류: -s는 int
        int result2 =-s;

        System.out.println(s);
        System.out.println(result2);
    }
}
