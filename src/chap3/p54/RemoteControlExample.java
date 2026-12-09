package chap3.p54;

public class RemoteControlExample {
    public static void main(String[] args){
        RemoteControl rc;
        rc = new Television();
        rc.turnOn();
        rc.turnOff();


        rc= new Audio();
        rc.turnOn();
        rc.turnOff();


        //p57 ----------------------------------------\
        RemoteControl rc2= new RemoteControl() {

            @Override
            public void turnOn() {
                System.out.println("RemoteControl - turnOn");
            }

            @Override
            public void turnOff() {
                System.out.println("RemoteControl - turnOff");
            }

            @Override
            public void setMaxVolume(int volume) {
            }
        };

        rc2.turnOn();
        rc2.turnOff();
    }
}
