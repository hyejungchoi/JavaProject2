package Quiz.student;

import java.util.Scanner;

    class Student {
        private int Num;
        private String Name;

        public Student(int Num, String Name) {
            this.Num = Num;
            this.Name = Name;
        }

        public int getNum() {
            return Num;
        }

        public String getName() {
            return Name;
        }
    }

    public class Main {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            Student[] students = new Student[3];

            for (int i = 0; i < 3; i++) {
                int Num = sc.nextInt();
                String Name = sc.next();
                students[i] = new Student(Num, Name);
            }
                for (int j = 0; j < students.length; j++) {
                    System.out.println(students[j].getNum() + " " + students[j].getName());
                }
        }
    }
