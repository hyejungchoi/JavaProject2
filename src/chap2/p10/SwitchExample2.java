package chap2.p10;

import javax.swing.plaf.basic.BasicInternalFrameTitlePane;

public class SwitchExample2 {
    public static void main(String[] args){
        int time=(int)(Math.random()*4)+8;
        System.out.println("현재시간:"+ time);

        switch (time){
            case 8:
                System.out.println("출근");
            case 9:
                System.out.println("회의 시작");
            case 10:
                System.out.println("업무 시작");
            default:
                System.out.println("외근 나가기");
        }
    }
}
