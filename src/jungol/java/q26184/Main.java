package jungol.java.q26184;
//
//import java.util.Scanner;
//
//public class Main{
//    public static void main(String[] args){
//        Scanner sc= new Scanner(System.in);
//        int num= 12345;
//        while(true){
//            int pw = sc.nextInt();
//            if(pw==num){
//                System.out.println("Correct");
//                break;
//            }else{
//                System.out.println("Wrong");
//            }
//
//        }
//    }
//}

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String num = sc.next();

        while (true) {
            String pw = sc.next();
            if (pw.equals(num)) {
                System.out.println("Correct");
                break;
            } else {
                System.out.println("Wrong");
            }
        }
    }
}