package chap3.p14;

import chap1.p50.SignExample;

public class AirplaneExample {
    public static void main(String[] args){
        SuperAirplane sa = new SuperAirplane();
        sa.takeoff();
        sa.fly();
        sa.flyMode =SuperAirplane.SUPER;
        sa.fly();
        sa.flyMode = SuperAirplane.NORMAL;
        sa.fly();
        sa.land();
    }
}
