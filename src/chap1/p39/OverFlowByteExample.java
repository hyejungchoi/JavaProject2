package chap1.p39;

public class OverFlowByteExample {
    public static void main(String[] args){
        byte var1 = 125;

        for(int i=0; i<5; i++){
            var1++;
            System.out.println("var1: " + var1);
        }
    }
}
