package chap1.p67;

import java.math.BigDecimal; //자바 컴파일러가 파일 구조를 읽는 문법 규칙 때문에 먼저 적음.
// 패키지 선언 -> import 선언 -> class 선언 순서
public class AccuracyExample {
        public static void main(String[] args) {
            int apple = 1;
            int totalPieces = apple * 10;
            int number = 7;
            int temp = totalPieces - number;
            System.out.println(temp / 10.0);      // 방법 1: 정수로 계산

            BigDecimal piece = new BigDecimal("0.1");
            BigDecimal used = piece.multiply(BigDecimal.valueOf(number));
            System.out.println(BigDecimal.ONE.subtract(used));  // 방법 2
        }
    }
