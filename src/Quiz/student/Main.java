package Quiz.student;

import java.util.Scanner;

    class Student {
        private String Num;
        private String Name;

        public Student(String Num, String Name) {
            this.Num = Num;
            this.Name = Name;
        }

        public String getNum() {
            return Num;
        }

        public String getName() {
            return Name;
        }
    }

    public class Main {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            Student students[] = new Student[3];

            for (int i = 0; i < 3; i++) {
                String Num = sc.next();
                String Name = sc.next();
                students[i] = new Student(Num, Name);
            }
                for (int j = 0; j < students.length; j++) {
                    System.out.println(students[j].getNum() + " " + students[j].getName());
                }
        }
    }
