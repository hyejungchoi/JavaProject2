package chap4.p64;

import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

//야구게임
//1. 정수 난수 3개 발생
//(중복불가)
// 2. 게임 시작
//-3strike가 될 때까지 사용자 입력을 반복
//3. 무한loop/ if-else구문
public class Main {
    public static void main(String[] args) {
        Random random = new Random();
        Scanner sc = new Scanner(System.in);

        int[] ans = new int[3];
        int[] user = new int[3];

        // 1. 중복 없는 정수 난수 3개 발생 (1 ~ 9)
        for (int i = 0; i < ans.length; i++) {
            ans[i] = random.nextInt(9) + 1;
            for (int j = 0; j < i; j++) {
                if (ans[i] == ans[j]) {
                    i--;
                    break;
                }
            }
        }

        System.out.println("선택한 번호 : " + Arrays.toString(ans));

        //게임시작(3strike가 될때까지)
        while (true) {
            int strike = 0;
            int ball = 0;

            System.out.print("숫자 3개를 입력하세요 (공백 구분): ");
            for (int i = 0; i < user.length; i++) {
                user[i] = sc.nextInt();
            }

            // Strike, Ball 판정
            for (int i = 0; i < ans.length; i++) {
                for (int j = 0; j < user.length; j++) {
                    if (ans[i] == user[j]) {
                        if (i == j) {
                            strike++;
                        } else {
                            ball++;
                        }
                    }
                }
            }

            // 3. 결과 판정 및 종료 조건 (if-else 구문 활용)
            if (strike == 3) {
                System.out.println("3 Strike! 게임을 종료합니다.");
                break;
            } else if (strike == 0 && ball == 0) {
                System.out.println("Out!");
            } else {
                System.out.println(strike + " Strike, " + ball + " Ball");
            }
        }
        }
    }


