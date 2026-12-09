package Quiz.student.q29484;

public class Main {
    public static void main(String[] args){
        String str= "Hello, world!";
        String a = str.substring(0, 1);
        String b = str.substring(4,5);
        String c = str.substring(12,13);

        System.out.println(a);
        System.out.println(b);
        System.out.println(c);

//        char d=str.charAt(len - 1);
//        System.out.println(d);
    }
}
//int len = str.length();
//str 문자열의 전체 문자 개수를 구해 정수형(int) 변수 len에 저장합니다.
//"Hello, world!"는 13글자이므로 len = 13입니다.

// String c= str.substring(len-1, len);
//len - 1은 12, len은 13이므로 str.substring(12, 13)과 같습니다.
//인덱스 12 이상 13 미만(12번 위치, 즉 마지막 문자)을 잘라내어 "!"가 c에 저장됩니다.
//int n =str.indexOf("")를 활용하면 위치를 찾을 수 있음