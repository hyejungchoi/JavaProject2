package chap2.p65;

public class RunningAnimal {
    public static void main(String[] args){
        Animal ani1 = new Animal();
        ani1.setName("Cat2");
        ani1.age = 10;
//        ani1.name = "Cat";


        System.out.println(ani1.getName());
        System.out.println(ani1.age);
    }
}
