package chap2.p74.SedanFactory;

import chap2.p74.Component.Tire;

public class Sedan {
    public static void main(String[] args){
        Tire compoTire = new Tire();
        compoTire.setSize(20);

        System.out.println(compoTire.getSize());
    }
}
