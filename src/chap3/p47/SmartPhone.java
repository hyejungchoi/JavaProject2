package chap3.p47;

public class SmartPhone extends Phone{
    public SmartPhone(String owner){
        super(owner);
    }

    public void internetSearch(){
        System.out.println("Search Internet");
    }
}
