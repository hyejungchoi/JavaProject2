package Quiz.student.q31787;

import java.util.Scanner;

class Player {
    private String name;
    private int level;
    private int health;

    public Player(String name, int level, int health) {
        this.name=name;
        this.level=level;
        this.health=health;
        // 전달받은 이름, 레벨, 체력을 인스턴스 변수에 저장하시오.
    }

    public String getName() {
        return name;
    }

    public int getLevel() {
        return level;
    }

    public int getHealth() {
        return health;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n =sc.nextInt();
        Player [] players= new Player[n];

        for (int i = 0; i< players.length; i++) {
            String name = sc.next();
            int level= sc.nextInt();
            int health= sc.nextInt();
            players[i]= new Player(name, level, health);
        }

        for(int i=0; i<players.length; i++){
            System.out.println(players[i].getName() + " " + players[i].getLevel() + " " + players[i].getHealth());
        }

    }
}

