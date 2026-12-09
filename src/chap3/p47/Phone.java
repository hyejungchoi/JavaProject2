package chap3.p47;

public abstract class Phone {
    public String owner;

    public Phone(String owner){
        this.owner = owner;
    }

    public void turnOn(){
        System.out.println("Turn on the phone");
    }

    public void turnOff(){
        System.out.println("Turn off the phone");
    }
}
