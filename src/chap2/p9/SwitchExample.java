package chap2.p9;

public class SwitchExample {
    public static void main(String[]args){
        int num =(int)(Math.random()*6)+1;

        switch(num){
            case 1:
                System.out.println("1 came out");
            break;
            case 2:
                System.out.println("2 came out");
            break;
            case 3:
                System.out.println("3 came out");
                break;
            case 4:
                System.out.println("4 came out");
                break;
            case 5:
                System.out.println("5 came out");
                break;
            case 6:
                System.out.println("6 came out");
                break;
        }
    }
}
